package com.example.aisupport.service;

import com.example.aisupport.dto.Booking;
import com.example.aisupport.dto.BookingFine;
import com.example.aisupport.dto.BookingInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;

@Service
@Slf4j
public class BookingTools {

//    private static final Map<String, Booking> BOOKING_MAP = Map.of(
//            "B-101", Booking.builder()
//                    .id("B-101")
//                    .ownerId("1")
//                    .status("ACTIVE")
//                    .startTime(LocalDateTime.now().plusDays(3))
//                    .price(new BigDecimal(1000))
//                    .build(),
//
//            "B-102", Booking.builder()
//                    .id("B-102")
//                    .ownerId("2")
//                    .status("ACTIVE")
//                    .startTime(LocalDateTime.now().plusHours(5))
//                    .price(new BigDecimal(1000))
//                    .build(),
//
//            "B-103", Booking.builder()
//                    .id("B-103")
//                    .ownerId("3")
//                    .status("ACTIVE")
//                    .startTime(LocalDateTime.now().plusHours(1))
//                    .price(new BigDecimal(1000))
//                    .build()
//    );
//
//    @Tool(description = "Возвращает статус и время начала конкретной брони по её номеру. " +
//            "Используй, когда пользователь спрашивает про свою бронь. " +
//            "Не используй для общих вопросов о правилах сервиса")
//    public BookingInfo getBookingStatus(
//            @ToolParam(description = "Номер брони, например B-101") String bookingId, ToolContext toolContext) {
//
//        log.info("TOOL getBookingStatus(bookingId={})", bookingId);
//
//        Booking booking = BOOKING_MAP.get(bookingId);
//
//        String userId = (String) toolContext.getContext().get("userId");
//
//        if (booking == null || !Objects.equals(userId, booking.ownerId())) {
//            throw new RuntimeException("Бронь не найдена. Номер имеет формат B-123.");
//        }
//
//        BookingInfo res = BookingInfo.builder()
//                .status(booking.status())
//                .startTime(booking.startTime())
//                .build();
//
//        log.info("TOOL getBookingStatus(res={})", res);
//
//        return res;
//    }
//
//    @Tool(description = """
//            Рассчитывает размер штрафа за отмену брони по её номеру. \
//            Только считает: саму бронь не отменяет и ничего не изменяет.
//            Размер штрафа зависит от времени, оставшегося до начала брони:
//            - больше 24 часов: штраф 0%;
//            - от 2 до 24 часов: штраф 20% от стоимости;
//            - меньше 2 часов: штраф 50% от стоимости.
//            Возвращает процент штрафа (percent) и его сумму (sum).
//            Используй, когда пользователь спрашивает, сколько будет стоить отмена, \
//            или хочет отменить бронь и нужно предупредить о штрафе.
//            Не используй для создания, изменения или отмены брони и для вопросов о \
//            цене бронирования.
//            Если бронь уже началась или прошла, возвращает ошибку. Номер брони нужно \
//            взять у пользователя, не придумывай его сам.
//            """)
//    public BookingFine calculateCancellationFee(
//            @ToolParam(description = "Номер брони, например B-101") String bookingId, ToolContext toolContext) {
//
//        log.info("TOOL calculateCancellationFee(bookingId={})", bookingId);
//
//        Booking booking = BOOKING_MAP.get(bookingId);
//
//        String userId = (String) toolContext.getContext().get("userId");
//
//        if (booking == null || !Objects.equals(userId, booking.ownerId())) {
//            throw new RuntimeException("Бронь не найдена. Номер имеет формат B-123.");
//        }
//
//        if (LocalDateTime.now().isAfter(booking.startTime())) {
//            throw new RuntimeException("Бронь уже прошла");
//        }
//
//        long timeLeft = Duration.between(LocalDateTime.now(), booking.startTime()).toSeconds();
//        int percent;
//        if (timeLeft < 7200) {
//            percent = 50;
//        } else if (timeLeft > 86400) {
//            percent = 0;
//        } else {
//            percent = 20;
//        }
//        BigDecimal sum = booking.price()
//                .multiply(BigDecimal.valueOf(100 - percent))
//                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
//
//        BookingFine res = BookingFine.builder().percent(percent).sum(sum).build();
//
//        log.info("TOOL calculateCancellationFee(res={})", res);
//
//        return res;
//    }
//
//    @Tool(description = "Возвращает текущую дату и время сервера (ISO-8601, без часового пояса). "
//            + "Вызывай, когда нужно знать «сейчас»: сегодняшнюю дату, день недели, время, "
//            + "или разобрать относительные даты вроде «завтра». "
//            + "Не нужен для явно заданных дат.")
//    public LocalDateTime getCurrentDateTime() {
//        return LocalDateTime.now();
//    }
}
