package com.example.connectingyou.controller.platform;

import com.example.connectingyou.dto.platform.billercontroller.request.UploadMeterReadingPhotoRequestDto;
import com.example.connectingyou.dto.platform.billercontroller.response.GetCustomerMetersResponseDto;
import com.example.connectingyou.dto.platform.billercontroller.response.UploadMeterReadingPhotoResponseDto;
import com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.response.ApplicationResponse;
import com.example.connectingyou.service.platform.BillerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/platform/biller")
public class BillerController {

  private final BillerService billerService;

  @GetMapping("/areas/{areaId}/customers")
  public ResponseEntity<ApplicationResponse<Page<GetCustomerResponseDto>>> getAllCustomers(
      @NotNull @PathVariable Long areaId,
      @AuthenticationPrincipal Users biller,
      @RequestParam(required = false, defaultValue = "0") int page,
      @RequestParam(required = false, defaultValue = "8") int size,
      @RequestParam(required = false) String search) {

    Page<GetCustomerResponseDto> customerList =
        billerService.getAllCustomers(areaId, biller, page, size, search);

    ApplicationResponse<Page<GetCustomerResponseDto>> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the customers list", customerList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @GetMapping("/areas/{areaId}/customers/{customerId}/meters")
  public ResponseEntity<ApplicationResponse<GetCustomerMetersResponseDto>> getCustomerMeters(
      @NotNull @PathVariable Long areaId,
      @NotNull @PathVariable Long customerId,
      @AuthenticationPrincipal Users biller) {

    GetCustomerMetersResponseDto customerList =
        billerService.getCustomerMeters(areaId, customerId, biller);

    ApplicationResponse<GetCustomerMetersResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.OK.value(), "Fetched All the customer meters", customerList);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @PostMapping("areas/{areaId}/customers/{customerId}/meters/{meterId}/upload")
  public ResponseEntity<ApplicationResponse<UploadMeterReadingPhotoResponseDto>> uploadMeterPhoto(
      @NotNull @PathVariable Long areaId,
      @NotNull @PathVariable Long customerId,
      @NotNull @PathVariable Long meterId,
      @Valid @RequestBody UploadMeterReadingPhotoRequestDto request,
      @AuthenticationPrincipal Users user) {

    UploadMeterReadingPhotoResponseDto details =
        billerService.uploadMeterPhoto(areaId, customerId, meterId, request, user);

    ApplicationResponse<UploadMeterReadingPhotoResponseDto> response =
        new ApplicationResponse<>(
            HttpStatus.CREATED.value(), "Details added successfully", details);
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }
}

/*
S3 Config

Bean Config:

@Configuration
public class S3Config {

    @Value("${aws.credentials.access-key}")
    private String accessKey;

    @Value("${aws.credentials.secret-key}")
    private String secretKey;

    @Value("${aws.s3.region}")
    private String region;

    @Bean
    public S3Client s3Client() {
        AwsBasicCredentials credentials = AwsBasicCredentials.create(accessKey, secretKey);

        return S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(StaticCredentialsProvider.create(credentials))
                .build();
    }
}



UPLOAD-SERVICE

@Service
public class S3Service {

    @Value("${aws.s3.bucket}")
    private String bucket;

    private final S3Client s3Client;

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String uploadFile(MultipartFile file) {
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        try {
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucket)
                    .key(fileName)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(request,
                    RequestBody.fromBytes(file.getBytes()));

            return fileName;

        } catch (Exception e) {
            throw new RuntimeException("File upload failed", e);
        }
    }
}


UPLOAD-CONTROLLER:

@RestController
@RequestMapping("/files")
public class FileController {

    private final S3Service s3Service;

    public FileController(S3Service s3Service) {
        this.s3Service = s3Service;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam MultipartFile file) {

        String fileKey = s3Service.uploadFile(file);

        return ResponseEntity.ok(fileKey);
    }
}


PRE-SIGNED URL

public String generatePresignedUrl(String key) {

    S3Presigner presigner = S3Presigner.create();

    GetObjectRequest getObjectRequest = GetObjectRequest.builder()
            .bucket(bucket)
            .key(key)
            .build();

    GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
            .signatureDuration(Duration.ofMinutes(10))
            .getObjectRequest(getObjectRequest)
            .build();

    return presigner.presignGetObject(presignRequest)
            .url()
            .toString();
}



Upload + SAVE DB

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final S3Service s3Service;

    public SubmissionService(SubmissionRepository submissionRepository,
                             AssignmentRepository assignmentRepository,
                             UserRepository userRepository,
                             S3Service s3Service) {
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
        this.s3Service = s3Service;
    }

    public SubmissionResponse submit(Long assignmentId,
                                     MultipartFile file,
                                     String email) {

        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        String fileKey = s3Service.uploadFile(file);

        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setFileKey(fileKey);
        submission.setSubmittedAt(LocalDateTime.now());

        submissionRepository.save(submission);

        return new SubmissionResponse(submission.getSubmissionId(), fileKey);
    }
}

 */
