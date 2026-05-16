package com.htc.movieticketbooking.serviceimpl;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.dto.BookingDTO;
import com.htc.movieticketbooking.dto.MovieDTO;
import com.htc.movieticketbooking.dto.ShowDTO;
import com.htc.movieticketbooking.entity.Booking;
import com.htc.movieticketbooking.entity.Movie;
import com.htc.movieticketbooking.entity.Seat;
import com.htc.movieticketbooking.entity.Show;
import com.htc.movieticketbooking.entity.Ticket;
import com.htc.movieticketbooking.entity.Users;
import com.htc.movieticketbooking.enums.BookingStatus;
import com.htc.movieticketbooking.enums.SeatStatus;
import com.htc.movieticketbooking.exception.BookingNotFoundException;
import com.htc.movieticketbooking.exception.MovieNotFoundException;
import com.htc.movieticketbooking.exception.SeatUnavailableException;
import com.htc.movieticketbooking.exception.ShowNotFoundException;
import com.htc.movieticketbooking.exception.UserNotFoundException;
import com.htc.movieticketbooking.repository.BookingRepository;
import com.htc.movieticketbooking.repository.SeatRepository;
import com.htc.movieticketbooking.repository.ShowRepository;
import com.htc.movieticketbooking.repository.TicketRepository;
import com.htc.movieticketbooking.repository.UserRepository;
import com.htc.movieticketbooking.service.BookingService;
import com.htc.movieticketbooking.service.EmailServiceImpl;
import com.htc.movieticketbooking.util.DtoConverter;
import com.itextpdf.text.DocumentException;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService{

	
    private BookingRepository bookingRepository;
	private UserRepository userRepository;
	private ShowRepository showRepository;
	private ShowServiceImpl showServiceImpl;
	private SeatRepository seatRepository;
	private DtoConverter dtoConverter;
	private TicketRepository ticketRepository;
	@Autowired
	private EmailServiceImpl emailServiceImpl;
	@Autowired
	private SeatServiceImpl seatServiceImpl;

	
	public BookingServiceImpl(BookingRepository bookingRepository, UserRepository userRepository,
			ShowRepository showRepository,ShowServiceImpl showServiceImpl, SeatRepository seatRepository,DtoConverter dtoConverter, TicketRepository ticketRepository) {
		super();
		this.bookingRepository = bookingRepository;
		this.userRepository = userRepository;
		this.showRepository = showRepository;
		this.showServiceImpl=showServiceImpl;
		this.seatRepository = seatRepository;
		this.dtoConverter=dtoConverter;
		this.ticketRepository=ticketRepository;
	}

	@Transactional
	@Override
	public BookingDTO createBooking(int userId, int showId, List<String> seatno) throws UserNotFoundException, ShowNotFoundException, SeatUnavailableException, IOException, DocumentException {
		Users user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ShowNotFoundException("Show not found with ID: " + showId));


        List<Seat> seatList=new ArrayList<Seat>();
      	 for(String seatNo:seatno)
      	 {
      		Seat seatDTO= seatRepository.findBySeatNumberAndShow_ShowId(seatNo, showId);
      		 seatList.add(seatDTO);
      	 }
      	if (seatList.isEmpty()) {
            throw new SeatUnavailableException("Seats not found");
        }
      	if (seatList.isEmpty()) {
            throw new SeatUnavailableException("Seats not found");
        }
        
        for(Seat seat:seatList)
        {
        	if(seat.getSeatStatus()==SeatStatus.OCCUPIED)
        	{
        		throw new SeatUnavailableException("Seat Already Booked");
        	}
        	else {
        		seat.setSeatStatus(SeatStatus.OCCUPIED);
        		seatServiceImpl.updateSeatStatus(seat.getSeatId(), seat.getSeatStatus());
        	}
        }
      Booking booking = new Booking();
      booking.setUsers(user);
      booking.setShow(show);
      booking.setBookingDateTime(LocalDateTime.now());
      double totalAmount=show.getPrice()*seatList.size();
      booking.setTotalAmount(totalAmount);
      booking.setStatus(BookingStatus.CONFIRMED);
      
      
      
      booking = bookingRepository.save(booking);
      
      emailServiceImpl.sendEmail(booking,seatList.stream().map(Seat::getSeatNumber).collect(Collectors.toList()));
      //paymeny
    
      int availableSeats= show.getAvailableSeats()-seatList.size();
      show.setAvailableSeats(availableSeats);

      
      
      showServiceImpl.updateShow(dtoConverter.convertToDTO(show, ShowDTO.class));
      
      for(Seat seat:seatList)
      {
      	Ticket ticket=new Ticket();
      	ticket.setBooking(booking);
      	ticket.setSeat(seat);
      	ticket.setShow(show);
      	ticketRepository.save(ticket);
      }
        
		return dtoConverter.convertToDTO(booking, BookingDTO.class);
	}

	
	public BookingDTO getBookingById(int bookingId) throws BookingNotFoundException {
		Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));
        return dtoConverter.convertToDTO(booking, BookingDTO.class);
	}

	@Override
	public List<Booking> getAllBookings() {
		
		return bookingRepository.findAll();
	}

	@Override
	public BookingDTO cancelBooking(int bookingId) throws BookingNotFoundException {
		Booking booking=bookingRepository.findById(bookingId).orElseThrow(()->new BookingNotFoundException("Booking Record Not Found"));
		
		booking.setStatus(BookingStatus.CANCELLED);
		bookingRepository.save(booking);
		List<Ticket> ticketList=booking.getTickets();
		for(Ticket ticket:ticketList)
		{
			
		}
		
		return null;
	}
   
}
