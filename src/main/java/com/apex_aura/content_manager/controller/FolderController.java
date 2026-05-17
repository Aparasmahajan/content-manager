package com.apex_aura.content_manager.controller;

import com.apex_aura.content_manager.dto.ResponseDTO;
import com.apex_aura.content_manager.dto.request.FolderAccessRequest;
import com.apex_aura.content_manager.dto.request.FolderAdminRequest;
import com.apex_aura.content_manager.dto.request.FolderRequest;
import com.apex_aura.content_manager.entity.FolderAdmin;
import com.apex_aura.content_manager.repository.FolderAccessRepository;
import com.apex_aura.content_manager.repository.FolderAdminRepository;
import com.apex_aura.content_manager.repository.FolderRepository;
import com.apex_aura.content_manager.service.FolderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class FolderController {
    private final FolderService folderService;
    private final FolderAdminRepository folderAdminRepository;
    private final FolderRepository folderRepository;
    private final FolderAccessRepository folderAccessRepository;

    public FolderController(FolderService folderService,
                            FolderAdminRepository folderAdminRepository,
                            FolderRepository folderRepository,
                            FolderAccessRepository folderAccessRepository) {
        this.folderService = folderService;
        this.folderAdminRepository = folderAdminRepository;
        this.folderRepository = folderRepository;
        this.folderAccessRepository = folderAccessRepository;
    }

    @PostMapping("/createFolder")
    ResponseDTO createPortalInfo(@RequestBody FolderRequest folderRequest, HttpServletRequest request) {
        return folderService.createFolder(folderRequest, request);
    }


    @GetMapping("/getFolderDetails")
    public ResponseDTO getFolderDetails(@RequestParam Long folderId, HttpServletRequest request) {
        return folderService.getFolderDetails(folderId, request);
    }


    @GetMapping("/getPortalFolders")
    public ResponseDTO getFolderDetailsByPortalId(@RequestParam Long portalId, HttpServletRequest request) {
        return folderService.getFolderDetailsByPortalId(portalId, request);
    }


    @PostMapping("/folderAccessUpdate")
    public ResponseDTO folderAccessUpdate(@RequestBody FolderAccessRequest folderAccessRequest, HttpServletRequest request) {
        return folderService.folderAccessUpdate(folderAccessRequest, request);
    }


    @PostMapping("/getFolderAdmins")
    public ResponseDTO getFolderAdmins(@RequestBody FolderAdminRequest folderAdminRequest, HttpServletRequest request) {
        return folderService.getFolderAdmins(folderAdminRequest, request);
    }

    @GetMapping("/folder/{folderId}/owners")
    public ResponseDTO getFolderOwners(@PathVariable Long folderId) {
        try {
            var owners = folderAdminRepository.findAllByFolder_FolderId(folderId);
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(owners).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @PostMapping("/folder-owner")
    public ResponseDTO addFolderOwner(@RequestBody java.util.Map<String, Object> body) {
        try {
            Long folderId = Long.valueOf(body.get("folderId").toString());
            Long userId = Long.valueOf(body.get("userId").toString());
            return folderRepository.findById(folderId).map(folder -> {
                FolderAdmin admin = FolderAdmin.builder().userId(userId).folder(folder).build();
                folderAdminRepository.save(admin);
                return ResponseDTO.builder().status("SUCCESS").message("Owner added").responseCode(2000).build();
            }).orElseGet(() -> ResponseDTO.builder().status("FAILURE").message("Folder not found").responseCode(5404).build());
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @GetMapping("/folder/{folderId}/access-users")
    public ResponseDTO getFolderAccessUsers(@PathVariable Long folderId) {
        try {
            var accessList = folderAccessRepository.findByFolder_FolderId(folderId);
            var result = accessList.stream().map(a -> {
                java.util.LinkedHashMap<String, Object> m = new java.util.LinkedHashMap<>();
                m.put("userId", a.getUserId());
                m.put("grantedAt", a.getGrantedAt());
                m.put("expiresAt", a.getExpiresAt());
                return (java.util.Map<String, Object>) m;
            }).toList();
            return ResponseDTO.builder().status("SUCCESS").message("SUCCESS").responseCode(2000).data(result).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @DeleteMapping("/folder/{folderId}/access/{userId}")
    public ResponseDTO revokeFolderAccess(@PathVariable Long folderId, @PathVariable Long userId) {
        try {
            folderAccessRepository.deleteByFolder_FolderIdAndUserId(folderId, userId);
            return ResponseDTO.builder().status("SUCCESS").message("Access revoked").responseCode(2000).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }

    @DeleteMapping("/deleteFolder")
    public ResponseDTO deleteFolder(@RequestParam Long folderId, HttpServletRequest request) {
        return folderService.deleteFolder(folderId, request);
    }

    @DeleteMapping("/folder-owner/{folderId}/{userId}")
    public ResponseDTO removeFolderOwner(@PathVariable Long folderId, @PathVariable Long userId) {
        try {
            var admins = folderAdminRepository.findAllByFolder_FolderId(folderId)
                    .stream().filter(a -> a.getUserId().equals(userId)).toList();
            folderAdminRepository.deleteAll(admins);
            return ResponseDTO.builder().status("SUCCESS").message("Owner removed").responseCode(2000).build();
        } catch (Exception e) {
            return ResponseDTO.builder().status("FAILURE").message(e.getMessage()).responseCode(5000).build();
        }
    }
}
