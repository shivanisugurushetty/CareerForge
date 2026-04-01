# careerforge
## System Architecture

```mermaid
classDiagram
    direction TB

    %% ========== SINGLETON ==========
    class CareerPortal {
        -CareerPortal instance$
        -Map~String, Student~ studentMap
        -Map~String, Employer~ employerMap
        -List~JobPosting~ jobPostings
        -List~BaseApplication~ applications
        -EventManager eventManager
        -CareerPortal()
        +getInstance()$ CareerPortal
        +registerStudent(Student)
        +registerEmployer(Employer)
        +addJobPosting(JobPosting)
        +addApplication(BaseApplication)
        +getJobPostings() List~JobPosting~
        +getStudentById(String) Student
        +saveData() void
        +loadData() void
    }

    %% ========== USER HIERARCHY ==========
    class User {
        <<abstract>>
        #String userId
        #String firstName
        #String lastName
        #String email
        #String password
        +getUserId() String
        +getFirstName() String
        +getLastName() String
        +getEmail() String
    }

    class Student {
        -String major
        -double gpa
        -int graduationYear
        -Resume resume
        -List~BaseApplication~ applications
        +getResume() Resume
        +setResume(Resume)
        +addApplication(BaseApplication)
        +getApplications() List~BaseApplication~
    }

    class Employer {
        -String companyName
        -List~JobPosting~ postedJobs
        +postJob(JobPosting)
        +getPostedJobs() List~JobPosting~
    }

    class Admin {
        -String role
        +viewDashboard()
        +generateReport()
    }

    User <|-- Student
    User <|-- Employer
    User <|-- Admin

    %% ========== BUILDER ==========
    class Resume {
        -Education education
        -List~String~ skills
        -List~Experience~ experiences
        -List~Project~ projects
        -List~String~ certifications
        +getEducation() Education
        +getSkills() List~String~
        +getExperiences() List~Experience~
        +getProjects() List~Project~
        +getCertifications() List~String~
    }

    class ResumeBuilder {
        -Resume resume
        +ResumeBuilder()
        +setEducation(Education) ResumeBuilder
        +addSkill(String) ResumeBuilder
        +addExperience(Experience) ResumeBuilder
        +addProject(Project) ResumeBuilder
        +addCertification(String) ResumeBuilder
        +build() Resume
    }

    class Education {
        -String university
        -String degree
        -double gpa
    }

    class Experience {
        -String company
        -String role
        -String duration
        -String description
    }

    class Project {
        -String name
        -String technologies
        -String description
    }

    ResumeBuilder ..> Resume : builds
    Resume *-- Education
    Resume o-- Experience
    Resume o-- Project
    Student *-- Resume

    %% ========== FACTORY METHOD ==========
    class JobPosting {
        <<interface>>
        +getJobId() String
        +getTitle() String
        +getCompany() String
        +getLocation() String
        +getRequiredSkills() List~String~
        +getDeadline() Date
        +getStatus() String
        +getType() String
    }

    class InternshipPosting {
        -String jobId
        -String title
        -String company
        -String location
        -List~String~ requiredSkills
        -Date deadline
        -String status
        -String duration
        -double stipend
        -boolean academicCredit
    }

    class CoOpPosting {
        -String jobId
        -String title
        -String company
        -String location
        -List~String~ requiredSkills
        -Date deadline
        -String status
        -String rotationCycle
        -int durationMonths
    }

    class FullTimePosting {
        -String jobId
        -String title
        -String company
        -String location
        -List~String~ requiredSkills
        -Date deadline
        -String status
        -double salaryMin
        -double salaryMax
        -boolean hasBenefits
        -double signingBonus
    }

    class JobPostingFactory {
        <<abstract>>
        +createPosting(Map~String,String~ details)* JobPosting
    }

    class InternshipFactory {
        +createPosting(Map~String,String~ details) JobPosting
    }

    class CoOpFactory {
        +createPosting(Map~String,String~ details) JobPosting
    }

    class FullTimeFactory {
        +createPosting(Map~String,String~ details) JobPosting
    }

    JobPosting <|.. InternshipPosting
    JobPosting <|.. CoOpPosting
    JobPosting <|.. FullTimePosting
    JobPostingFactory <|-- InternshipFactory
    JobPostingFactory <|-- CoOpFactory
    JobPostingFactory <|-- FullTimeFactory
    JobPostingFactory ..> JobPosting : creates

    %% ========== STRATEGY ==========
    class RecommendationStrategy {
        <<interface>>
        +calculateScore(BaseApplication) int
    }

    class SkillMatchStrategy {
        +calculateScore(BaseApplication) int
    }

    class MajorMatchStrategy {
        -String targetMajor
        +calculateScore(BaseApplication) int
    }

    class LocationMatchStrategy {
        -String preferredLocation
        +calculateScore(BaseApplication) int
    }

    class RecommendationEngine {
        -RecommendationStrategy strategy
        +setStrategy(RecommendationStrategy)
        +recommend(List~BaseApplication~) void
    }

    RecommendationStrategy <|.. SkillMatchStrategy
    RecommendationStrategy <|.. MajorMatchStrategy
    RecommendationStrategy <|.. LocationMatchStrategy
    RecommendationEngine o-- RecommendationStrategy

    %% ========== STATE ==========
    class ApplicationState {
        <<interface>>
        +submit(BaseApplication)
        +review(BaseApplication)
        +scheduleInterview(BaseApplication)
        +makeOffer(BaseApplication)
        +accept(BaseApplication)
        +reject(BaseApplication)
        +withdraw(BaseApplication)
        +getStateName() String
    }

    class DraftState {
        +submit(BaseApplication)
        +withdraw(BaseApplication)
        +getStateName() String
    }

    class SubmittedState {
        +review(BaseApplication)
        +withdraw(BaseApplication)
        +getStateName() String
    }

    class UnderReviewState {
        +scheduleInterview(BaseApplication)
        +reject(BaseApplication)
        +withdraw(BaseApplication)
        +getStateName() String
    }

    class InterviewState {
        +makeOffer(BaseApplication)
        +reject(BaseApplication)
        +withdraw(BaseApplication)
        +getStateName() String
    }

    class OfferState {
        +accept(BaseApplication)
        +reject(BaseApplication)
        +withdraw(BaseApplication)
        +getStateName() String
    }

    class AcceptedState {
        +getStateName() String
    }

    class RejectedState {
        +getStateName() String
    }

    class WithdrawnState {
        +getStateName() String
    }

    ApplicationState <|.. DraftState
    ApplicationState <|.. SubmittedState
    ApplicationState <|.. UnderReviewState
    ApplicationState <|.. InterviewState
    ApplicationState <|.. OfferState
    ApplicationState <|.. AcceptedState
    ApplicationState <|.. RejectedState
    ApplicationState <|.. WithdrawnState

    %% ========== APPLICATION + DECORATOR ==========
    class ApplicationComponent {
        <<interface>>
        +getDescription() String
        +getStrength() int
    }

    class BaseApplication {
        -String applicationId
        -Student student
        -JobPosting job
        -Resume resume
        -ApplicationState currentState
        -List~String~ statusHistory
        +getDescription() String
        +getStrength() int
        +getApplicationId() String
        +getCurrentState() ApplicationState
        +setState(ApplicationState)
        +addStatusEntry(String)
    }

    class ApplicationDecorator {
        <<abstract>>
        #ApplicationComponent wrappedComponent
        +ApplicationDecorator(ApplicationComponent)
        +getDescription() String
        +getStrength() int
    }

    class CoverLetterDecorator {
        -String coverLetterText
        +getDescription() String
        +getStrength() int
    }

    class PortfolioDecorator {
        -String portfolioUrl
        +getDescription() String
        +getStrength() int
    }

    class ReferralDecorator {
        -String referrerName
        -String referrerEmail
        -String referrerTitle
        +getDescription() String
        +getStrength() int
    }

    class RecommendationDecorator {
        -String recommenderName
        -String letterContent
        +getDescription() String
        +getStrength() int
    }

    ApplicationComponent <|.. BaseApplication
    ApplicationComponent <|.. ApplicationDecorator
    ApplicationDecorator <|-- CoverLetterDecorator
    ApplicationDecorator <|-- PortfolioDecorator
    ApplicationDecorator <|-- ReferralDecorator
    ApplicationDecorator <|-- RecommendationDecorator
    ApplicationDecorator o-- ApplicationComponent : wraps
    BaseApplication o-- ApplicationState : currentState

    %% ========== OBSERVER ==========
    class EventManager {
        -Map~String, List~EventListener~~ listeners
        +subscribe(String eventType, EventListener)
        +unsubscribe(String eventType, EventListener)
        +notify(String eventType, Object data)
    }

    class EventListener {
        <<interface>>
        +update(String eventType, Object data)
    }

    class StudentNotificationListener {
        -Student student
        +update(String eventType, Object data)
    }

    class EmployerNotificationListener {
        -Employer employer
        +update(String eventType, Object data)
    }

    class AdminNotificationListener {
        -Admin admin
        +update(String eventType, Object data)
    }

    EventListener <|.. StudentNotificationListener
    EventListener <|.. EmployerNotificationListener
    EventListener <|.. AdminNotificationListener
    EventManager o-- EventListener

    %% ========== ITERATOR ==========
    class JobIterator {
        <<interface>>
        +hasNext() boolean
        +next() JobPosting
        +reset()
    }

    class JobListingIterator {
        -List~JobPosting~ jobs
        -int position
        -int pageSize
        +hasNext() boolean
        +next() JobPosting
        +reset()
        +getCurrentPage() int
    }

    class FilteredJobIterator {
        -List~JobPosting~ filteredJobs
        -int position
        -String filterType
        -String filterValue
        +hasNext() boolean
        +next() JobPosting
        +reset()
        +applyFilter(List~JobPosting~) List~JobPosting~
    }

    class JobCollection {
        <<interface>>
        +createIterator() JobIterator
    }

    class JobListingCollection {
        -List~JobPosting~ jobs
        +createIterator() JobIterator
        +createFilteredIterator(String, String) JobIterator
        +addJob(JobPosting)
    }

    JobIterator <|.. JobListingIterator
    JobIterator <|.. FilteredJobIterator
    JobCollection <|.. JobListingCollection
    JobListingCollection ..> JobIterator : creates

    %% ========== SERVICE & UI ==========
    class Main {
        +main(String[] args)$ void
    }

    class MainMenu {
        -Scanner scanner
        +display() void
        +handleStudentRegistration() void
        +handleStudentLogin() void
        +handleEmployerLogin() void
        +handleAdminLogin() void
    }

    class StudentMenu {
        -Scanner scanner
        -Student currentStudent
        +display() void
        +browseJobs() void
        +getRecommendations() void
        +applyForJob() void
        +viewApplications() void
        +enhanceApplication() void
        +findMentor() void
        +viewNotifications() void
    }

    class EmployerMenu {
        -Scanner scanner
        -Employer currentEmployer
        +display() void
        +postNewJob() void
        +viewPostedJobs() void
        +viewApplications() void
        +viewNotifications() void
    }

    class AdminMenu {
        -Scanner scanner
        -Admin currentAdmin
        +display() void
        +viewDashboard() void
        +viewAllStudents() void
        +viewAllEmployers() void
        +viewAllJobPostings() void
        +generateReport() void
    }

    Main ..> CareerPortal : gets instance
    Main ..> MainMenu : launches
    MainMenu ..> CareerPortal : reads/writes
    MainMenu ..> StudentMenu : opens
    MainMenu ..> EmployerMenu : opens
    MainMenu ..> AdminMenu : opens
    StudentMenu ..> CareerPortal : reads/writes
    StudentMenu ..> ResumeBuilder : uses
    StudentMenu ..> RecommendationEngine : uses
    StudentMenu ..> JobListingCollection : uses
    EmployerMenu ..> CareerPortal : reads/writes
    EmployerMenu ..> JobPostingFactory : uses
    AdminMenu ..> CareerPortal : reads

    %% ========== KEY RELATIONSHIPS ==========
    CareerPortal o-- Student
    CareerPortal o-- Employer
    CareerPortal o-- JobPosting
    CareerPortal o-- BaseApplication
    CareerPortal *-- EventManager
    Student o-- BaseApplication
    Employer o-- JobPosting
    BaseApplication --> Student
    BaseApplication --> JobPosting
