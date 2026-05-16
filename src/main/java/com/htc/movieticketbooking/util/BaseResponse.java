package com.htc.movieticketbooking.util;


@lombok.Data
public class BaseResponse<T> {
	private String message;
	private T Data;
	private int status;

}
