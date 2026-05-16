package com.htc.movieticketbooking.util;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import com.htc.movieticketbooking.entity.Booking;
import com.htc.movieticketbooking.entity.Ticket;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BarcodeQRCode;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
public class TicketPdfGenerator {



    public static File generateTicketPdf(Booking booking,List<String> Seatno) throws IOException, DocumentException {
        String directoryPath = "E:\\excelFiles\\pdftest\\";
        String filePath = directoryPath + "booking_id_" + booking.getBookingId() + ".pdf";

       
        if (!Files.exists(Paths.get(directoryPath))) {
            Files.createDirectories(Paths.get(directoryPath));
        }

        File file = new File(filePath);
        Rectangle ticketLayout = new Rectangle(PageSize.A6.rotate());
        ticketLayout.setBackgroundColor(new BaseColor(245, 245, 245));
        Document document = new Document(ticketLayout, 20, 20, 20, 20);
        PdfWriter.getInstance(document, new FileOutputStream(file));
        document.open();

        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, BaseColor.WHITE);
        PdfPCell headerCell = new PdfPCell(new Phrase("🎬 MOVIE TICKET 🎬", headerFont));
        headerCell.setBackgroundColor(new BaseColor(220, 53, 69));
        headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        headerCell.setBorder(Rectangle.NO_BORDER);
        headerCell.setPadding(12f);

        PdfPTable headerTable = new PdfPTable(1);
        headerTable.setWidthPercentage(100);
        headerTable.addCell(headerCell);
        document.add(headerTable);

        document.add(Chunk.NEWLINE);

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingBefore(8f);
        table.setSpacingAfter(8f);

        addDetailCell(table, "Booking ID:");
        addValueCell(table, String.valueOf(booking.getBookingId()));

        addDetailCell(table, "User:");
        addValueCell(table, booking.getUsers().getFirstName() + " " + booking.getUsers().getLastName());

        addDetailCell(table, "Email:");
        addValueCell(table, booking.getUsers().getUserEmail());

        addDetailCell(table, "Movie:");
        addValueCell(table, booking.getShow().getMovie().getTitle());

        addDetailCell(table, "Date:");
        addValueCell(table, String.valueOf(booking.getShow().getDate()));

        addDetailCell(table, "Show Time:");
        addValueCell(table, booking.getShow().getShowTime().toString());

        addDetailCell(table, "Seats:");
        addValueCell(table, String.join(", ", Seatno));

        addDetailCell(table, "Total Price:");
        addValueCell(table, "₹" + booking.getTotalAmount());

        document.add(table);

        document.add(Chunk.NEWLINE);

        // QR Code Section
        PdfPTable qrTable = new PdfPTable(1);
        qrTable.setWidthPercentage(100);

        BarcodeQRCode qrCode = new BarcodeQRCode("Booking ID: " + booking.getBookingId(), 100, 100, null);
        Image qrImage = qrCode.getImage();
        qrImage.setAlignment(Element.ALIGN_CENTER);
        PdfPCell qrCell = new PdfPCell(qrImage, true);
        qrCell.setBorderColor(new BaseColor(220, 53, 69));
        qrCell.setBorderWidth(2f);
        qrCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        qrCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        qrCell.setPadding(6f);
        qrTable.addCell(qrCell);

        document.add(qrTable);

        document.close();

        return file;
    }

    private static void addDetailCell(PdfPTable table, String text) {
        Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.DARK_GRAY);
        PdfPCell cell = new PdfPCell(new Phrase(text, labelFont));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(6f);
        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        table.addCell(cell);
    }

    private static void addValueCell(PdfPTable table, String text) {
        Font valueFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);
        PdfPCell cell = new PdfPCell(new Phrase(text, valueFont));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(6f);
        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        table.addCell(cell);
    }

}
