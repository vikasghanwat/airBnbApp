package com.vikas.project.airBnbApp.service;

import com.stripe.model.Event;
import com.vikas.project.airBnbApp.dto.BookingDto;
import com.vikas.project.airBnbApp.dto.BookingRequest;
import com.vikas.project.airBnbApp.dto.GuestDto;

import java.util.List;

public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    String initiatePayments(Long bookingId);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    String getBookingStatus(Long bookingId);
}

