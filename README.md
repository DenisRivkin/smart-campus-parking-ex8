# Smart Campus Parking - Exercise 8 Submission

## Team Details
* **Student 1:** Denis Rivkin (Zuravlov) | 318547007
* **Student 2:** Dvir Klein | 318931169
* **GitHub Repository:** [https://github.com/DenisRivkin/smart-campus-parking-ex8]
* **Course:** 61756 - Software Engineering Methods, Braude College of Engineering, Karmiel

## Build & Verify (No MySQL Needed for Domain Tests)
1. Open `ex8/pom.xml` in IntelliJ IDEA Ultimate (BellSoft Liberica Full JDK 25) and run **Sync All Maven Projects** (`Ctrl + Shift + O`).
2. Run `ParkingDomainPatternsTest` directly from IntelliJ (or `mvn test -pl parking-server -Dtest=ParkingDomainPatternsTest`) -> **6/6 GREEN** in-memory.
3. Verify existing suites remain GREEN (`OcsfPlusFrameworkTest`, `ParkingClientServiceTest`, `ParkingBoardControllerTest`).

## Verification Checklist
- [V] `AvailableState` & `ReservedState` (`test01`) - PASSED
- [V] `StandardZoneStrategy` & `PeakHoursPricingStrategy` (`test02`) - PASSED
- [V] `AuditLogReservationDecorator` (`test03`) - PASSED
- [V] `QuotaValidationDecorator` (`test04`) - PASSED
- [V] AI-assisted `test05_maintenanceSpotAndQuotaReleaseRecovery` - PASSED
- [V] `SpotEventPublisher` & `AuditSpotObserver` (`test06`) - PASSED
