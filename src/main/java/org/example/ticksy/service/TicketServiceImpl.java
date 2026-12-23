package org.example.ticksy.service;
import jakarta.transaction.Transactional;
import org.example.ticksy.dto.request.TicketCreateRequest;
import org.example.ticksy.dto.response.TicketResponse;
import org.example.ticksy.dto.response.TicketThreadResponse;
import org.example.ticksy.entity.User;
import org.example.ticksy.enums.RoleName;
import org.example.ticksy.repository.*;
import lombok.RequiredArgsConstructor;
import org.example.ticksy.repository.TicketRepository;
import org.example.ticksy.service.Interfaces.TicketService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final TicketThreadRepository threadRepository;
    private final TicketActivityRepository activityRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final TeamRepository teamRepository;
    private final CategoryRepository categoryRepository;
    private final StorageService storageService;


    @Override
    @Transactional
    public TicketResponse createFromWeb(TicketCreateRequest request, List<MultipartFile> files, User creator) {
        if(creator.getRole() == RoleName.WATCHER){
            throw new ApiException(HttpStatus.FORBIDDEN,"Watchers have read only access ");
        }
    }

    @Override
    public TicketResponse getTicketDetails(Integer ticketId) {
        return null;
    }

    @Override
    public Page<TicketResponse> listVisibleTickets(User currrentUser, Pageable pageable) {
        return null;
    }

    @Override
    public List<TicketThreadResponse> getThreads(Integer ticketId) {
        return List.of();
    }

    @Override
    public TicketThreadResponse addReply(Integer ticketId, String message, User author, List<MultipartFile> file) {
        return null;
    }
}
