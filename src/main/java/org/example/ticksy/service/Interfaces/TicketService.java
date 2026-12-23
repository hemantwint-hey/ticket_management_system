package org.example.ticksy.service.Interfaces;

import org.example.ticksy.dto.request.TicketCreateRequest;
import org.example.ticksy.dto.response.TicketResponse;
import org.example.ticksy.dto.response.TicketThreadResponse;
import org.example.ticksy.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TicketService {
    TicketResponse createFromWeb(TicketCreateRequest request, List<MultipartFile> files, User creator);
    TicketResponse getTicketDetails(Integer ticketId);
    Page<TicketResponse> listVisibleTickets(User currrentUser, Pageable pageable);
    List<TicketThreadResponse> getThreads(Integer ticketId);
    TicketThreadResponse addReply(Integer ticketId,String message , User author, List<MultipartFile> file);
}
