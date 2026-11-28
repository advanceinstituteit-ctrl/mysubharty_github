package com.example.data

import com.example.model.AcademicProgram
import com.example.model.CampusNotice
import com.example.model.CourseFaculty
import com.example.model.DayOfWeekSlot
import com.example.model.DegreeLevel
import com.example.model.NoticeCategory
import com.example.model.SessionType
import com.example.model.StudentProfile
import com.example.model.SubjectAttendance
import com.example.model.TimetableSlot

object SvsuRepository {

    val currentStudent = StudentProfile(
        name = "Aarav Sharma",
        enrollmentNumber = "SVSU-24-CSE-0148",
        program = "B.Tech Computer Science & Engineering",
        semesterLabel = "Semester V",
        collegeName = "Subharti Institute of Technology & Engineering",
        cgpa = "8.74",
        creditsEarned = 104
    )

    val initialAttendance: List<SubjectAttendance> = listOf(
        SubjectAttendance("CSE-501", "Design & Analysis of Algorithms", 31, 34),
        SubjectAttendance("CSE-502", "Machine Learning Foundations", 28, 32),
        SubjectAttendance("CSE-503", "Database Management Systems", 25, 30),
        SubjectAttendance("CSE-504", "Computer Networks & Security", 22, 31),
        SubjectAttendance("CSE-505", "Mobile Application Development", 27, 29),
        SubjectAttendance("HUM-501", "Professional Ethics & Values", 19, 21)
    )

    val weeklyTimetable: List<TimetableSlot> = listOf(
        // Monday
        TimetableSlot(
            id = "mon_1",
            day = DayOfWeekSlot.MON,
            startTime = "09:00",
            endTime = "09:55",
            subjectCode = "CSE-501",
            subjectName = "Design & Analysis of Algorithms",
            facultyName = "Dr. Anurag Verma",
            room = "SITE Block A • 204",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "mon_2",
            day = DayOfWeekSlot.MON,
            startTime = "10:05",
            endTime = "11:00",
            subjectCode = "CSE-502",
            subjectName = "Machine Learning Foundations",
            facultyName = "Prof. Neha Tyagi",
            room = "SITE Block A • 208",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "mon_3",
            day = DayOfWeekSlot.MON,
            startTime = "11:20",
            endTime = "13:10",
            subjectCode = "CSE-505",
            subjectName = "Mobile Application Development Lab",
            facultyName = "Mr. Rohit Chaudhary",
            room = "Innovation Lab • 102",
            sessionType = SessionType.LAB
        ),
        TimetableSlot(
            id = "mon_4",
            day = DayOfWeekSlot.MON,
            startTime = "14:15",
            endTime = "15:10",
            subjectCode = "CSE-503",
            subjectName = "Database Management Systems",
            facultyName = "Dr. Shalini Gupta",
            room = "SITE Block B • 112",
            sessionType = SessionType.LECTURE
        ),

        // Tuesday
        TimetableSlot(
            id = "tue_1",
            day = DayOfWeekSlot.TUE,
            startTime = "09:00",
            endTime = "09:55",
            subjectCode = "CSE-504",
            subjectName = "Computer Networks & Security",
            facultyName = "Dr. Manoj Kumar",
            room = "SITE Block B • 301",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "tue_2",
            day = DayOfWeekSlot.TUE,
            startTime = "10:05",
            endTime = "11:55",
            subjectCode = "CSE-503",
            subjectName = "DBMS & SQL Optimization Lab",
            facultyName = "Dr. Shalini Gupta",
            room = "Computing Lab • 205",
            sessionType = SessionType.LAB
        ),
        TimetableSlot(
            id = "tue_3",
            day = DayOfWeekSlot.TUE,
            startTime = "13:30",
            endTime = "14:25",
            subjectCode = "HUM-501",
            subjectName = "Professional Ethics & Values",
            facultyName = "Dr. Kavita Joshi",
            room = "Vivekanand Hall • 104",
            sessionType = SessionType.SEMINAR
        ),

        // Wednesday
        TimetableSlot(
            id = "wed_1",
            day = DayOfWeekSlot.WED,
            startTime = "09:00",
            endTime = "09:55",
            subjectCode = "CSE-502",
            subjectName = "Machine Learning Foundations",
            facultyName = "Prof. Neha Tyagi",
            room = "SITE Block A • 208",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "wed_2",
            day = DayOfWeekSlot.WED,
            startTime = "10:05",
            endTime = "11:00",
            subjectCode = "CSE-501",
            subjectName = "Algorithms Problem-Solving Tutorial",
            facultyName = "Dr. Anurag Verma",
            room = "SITE Block A • 204",
            sessionType = SessionType.TUTORIAL
        ),
        TimetableSlot(
            id = "wed_3",
            day = DayOfWeekSlot.WED,
            startTime = "11:20",
            endTime = "12:15",
            subjectCode = "CSE-504",
            subjectName = "Computer Networks & Security",
            facultyName = "Dr. Manoj Kumar",
            room = "SITE Block B • 301",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "wed_4",
            day = DayOfWeekSlot.WED,
            startTime = "14:00",
            endTime = "15:50",
            subjectCode = "CSE-502",
            subjectName = "AI & Machine Learning Studio Lab",
            facultyName = "Prof. Neha Tyagi",
            room = "AI Center • 304",
            sessionType = SessionType.LAB
        ),

        // Thursday
        TimetableSlot(
            id = "thu_1",
            day = DayOfWeekSlot.THU,
            startTime = "09:00",
            endTime = "09:55",
            subjectCode = "CSE-505",
            subjectName = "Mobile Application Development",
            facultyName = "Mr. Rohit Chaudhary",
            room = "SITE Block A • 210",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "thu_2",
            day = DayOfWeekSlot.THU,
            startTime = "10:05",
            endTime = "11:00",
            subjectCode = "CSE-503",
            subjectName = "Database Management Systems",
            facultyName = "Dr. Shalini Gupta",
            room = "SITE Block B • 112",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "thu_3",
            day = DayOfWeekSlot.THU,
            startTime = "11:20",
            endTime = "12:15",
            subjectCode = "CSE-501",
            subjectName = "Design & Analysis of Algorithms",
            facultyName = "Dr. Anurag Verma",
            room = "SITE Block A • 204",
            sessionType = SessionType.LECTURE
        ),

        // Friday
        TimetableSlot(
            id = "fri_1",
            day = DayOfWeekSlot.FRI,
            startTime = "09:00",
            endTime = "10:50",
            subjectCode = "CSE-504",
            subjectName = "Network Security & Packet Lab",
            facultyName = "Dr. Manoj Kumar",
            room = "Cyber Lab • 308",
            sessionType = SessionType.LAB
        ),
        TimetableSlot(
            id = "fri_2",
            day = DayOfWeekSlot.FRI,
            startTime = "11:15",
            endTime = "12:10",
            subjectCode = "CSE-505",
            subjectName = "Mobile Application Development",
            facultyName = "Mr. Rohit Chaudhary",
            room = "SITE Block A • 210",
            sessionType = SessionType.LECTURE
        ),
        TimetableSlot(
            id = "fri_3",
            day = DayOfWeekSlot.FRI,
            startTime = "13:45",
            endTime = "14:40",
            subjectCode = "HUM-501",
            subjectName = "Swami Vivekananda Philosophy Circle",
            facultyName = "Dr. Kavita Joshi",
            room = "Mangarh Auditorium",
            sessionType = SessionType.SEMINAR
        ),

        // Saturday
        TimetableSlot(
            id = "sat_1",
            day = DayOfWeekSlot.SAT,
            startTime = "09:30",
            endTime = "11:00",
            subjectCode = "CSE-502",
            subjectName = "Capstone Project Mentorship",
            facultyName = "Prof. Neha Tyagi",
            room = "Innovation Hub • 101",
            sessionType = SessionType.TUTORIAL
        ),
        TimetableSlot(
            id = "sat_2",
            day = DayOfWeekSlot.SAT,
            startTime = "11:15",
            endTime = "12:30",
            subjectCode = "CSE-505",
            subjectName = "Open-Source & Hackathon Guild",
            facultyName = "Mr. Rohit Chaudhary",
            room = "Innovation Lab • 102",
            sessionType = SessionType.SEMINAR
        )
    )

    val campusNotices: List<CampusNotice> = listOf(
        CampusNotice(
            id = "notice_1",
            title = "Odd Semester End-Term Examination Schedule Released",
            summary = "Theory examinations for UG & PG programs begin Dec 14. Download admit cards after clearing attendance verification.",
            body = "The Controller of Examinations, Swami Vivekanand Subharti University, has published the finalized Odd Semester End-Term Examination timetable for all constituent colleges. Students must maintain a minimum of 75% aggregate attendance to be eligible for hall tickets. Admit cards will be available through departmental offices starting December 7.",
            dateLabel = "Today • 09:30 AM",
            department = "Office of Controller of Examinations",
            category = NoticeCategory.EXAM,
            isUrgent = true,
            referenceNumber = "SVSU/COE/2026/418"
        ),
        CampusNotice(
            id = "notice_2",
            title = "Subharti Unmesh 2026 — Annual Cultural & Tech Fest Registrations",
            summary = "Team entries open for Robotics Challenge, Hackathon, Classical Dance, and Fine Arts exhibitions.",
            body = "The Directorate of Student Welfare invites entries from all six university faculties for Subharti Unmesh 2026 at the Satyajit Ray Auditorium and Central Lawn. Cross-disciplinary teams are encouraged to register before December 5. Exciting prizes and merit certificates await winners across 28 events.",
            dateLabel = "Yesterday",
            department = "Directorate of Student Welfare",
            category = NoticeCategory.EVENT,
            isUrgent = false,
            referenceNumber = "SVSU/DSW/2026/192"
        ),
        CampusNotice(
            id = "notice_3",
            title = "Campus Placement Drive: Software, Data & Core Engineering",
            summary = "Pre-placement talks and aptitude assessments scheduled for final and pre-final year B.Tech, MCA, and MBA cohorts.",
            body = "The Training & Placement Cell is hosting a multi-company recruitment drive featuring leading IT, AI analytics, and core engineering recruiters. Eligible students with no active backlogs should register their updated resume profile at the T&P Portal by December 4 at 5:00 PM.",
            dateLabel = "2 days ago",
            department = "Training & Placement Cell",
            category = NoticeCategory.PLACEMENT,
            isUrgent = true,
            referenceNumber = "SVSU/TNP/2026/087"
        ),
        CampusNotice(
            id = "notice_4",
            title = "Central Library Extended Hours for Exam Preparation",
            summary = "Raja Kunwar Singh Subharti Central Library reading halls will remain open until 10:30 PM on weekdays.",
            body = "To support students during the upcoming examination season, the Central Library reading floors and digital journal terminals will operate from 8:00 AM to 10:30 PM Monday through Saturday. Students are requested to carry their valid SVSU identity card for evening access.",
            dateLabel = "4 days ago",
            department = "Central Library",
            category = NoticeCategory.ACADEMIC,
            isUrgent = false,
            referenceNumber = "SVSU/LIB/2026/054"
        ),
        CampusNotice(
            id = "notice_5",
            title = "Merit & Sports Scholarship Renewal Window",
            summary = "Submit academic transcripts and verification forms for the 2026–27 session scholarship disbursement.",
            body = "Students holding Swami Vivekanand Merit Scholarships or National/State Sports Scholarships must complete their annual renewal dossier at the Registrar Scholarship Desk along with latest semester grade sheets before December 18.",
            dateLabel = "6 days ago",
            department = "Office of the Registrar",
            category = NoticeCategory.ACADEMIC,
            isUrgent = false,
            referenceNumber = "SVSU/REG/2026/309"
        ),
        CampusNotice(
            id = "notice_6",
            title = "Practical Viva & Clinical Assessment Dates Published",
            summary = "Departmental lab practicals and hospital clinical postings assessments will run December 3 to December 10.",
            body = "Heads of Departments across Engineering, Science, Medicine, Dental, Pharmacy, and Allied Health Sciences have released batch-wise internal practical and clinical assessment rosters. Please verify your batch slot on the respective college notice board.",
            dateLabel = "1 week ago",
            department = "Academic Affairs",
            category = NoticeCategory.EXAM,
            isUrgent = false,
            referenceNumber = "SVSU/ACAD/2026/241"
        )
    )

    /**
     * Complete hardcoded catalog of Swami Vivekanand Subharti University (SVSU) programs
     * across all 6 faculties as specified.
     */
    val academicPrograms: List<AcademicProgram> = listOf(
        // =========================================================================
        // 1. Medicine, Dental & Allied Health (11 programs)
        // =========================================================================
        AcademicProgram(
            id = "med_mbbs",
            shortName = "MBBS",
            fullTitle = "Bachelor of Medicine & Bachelor of Surgery",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "5.5 Years (incl. Internship)",
            department = "Netaji Subhash Chandra Bose Subharti Medical College",
            description = "Comprehensive clinical and pre-clinical medical education backed by the 1,100+ bed Chhatrapati Shivaji Subharti Hospital.",
            highlights = listOf("NMC Recognized", "Clinical Rotations", "1-Year Compulsory Internship")
        ),
        AcademicProgram(
            id = "med_bds",
            shortName = "BDS",
            fullTitle = "Bachelor of Dental Surgery",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "5 Years (incl. Internship)",
            department = "Subharti Dental College & Hospital",
            description = "Hands-on dental surgery training with modern simulation clinics, prosthodontics, and oral healthcare practice.",
            highlights = listOf("DCI Recognized", "High Patient Footfall", "Modern Simulation Labs")
        ),
        AcademicProgram(
            id = "med_mds",
            shortName = "MDS",
            fullTitle = "Master of Dental Surgery",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.PG,
            duration = "3 Years",
            department = "Subharti Dental College & Hospital",
            description = "Postgraduate dental specialization spanning Orthodontics, Oral Surgery, Periodontology, Prosthodontics, and Conservative Dentistry.",
            highlights = listOf("9 Dental Specialties", "Clinical Research", "Advanced Implantology")
        ),
        AcademicProgram(
            id = "med_md",
            shortName = "MD",
            fullTitle = "Doctor of Medicine",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.PG,
            duration = "3 Years",
            department = "Netaji Subhash Chandra Bose Subharti Medical College",
            description = "Postgraduate clinical and paraclinical residency in General Medicine, Pediatrics, Anesthesiology, Pathology, Radiology, and Dermatology.",
            highlights = listOf("Residency Program", "Super-Specialty Exposure", "Thesis & Clinical Audits")
        ),
        AcademicProgram(
            id = "med_ms",
            shortName = "MS",
            fullTitle = "Master of Surgery",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.PG,
            duration = "3 Years",
            department = "Netaji Subhash Chandra Bose Subharti Medical College",
            description = "Surgical residency across General Surgery, Orthopedics, Ophthalmology, ENT, and Obstetrics & Gynecology.",
            highlights = listOf("Modular Operation Theatres", "Trauma Care Training", "Surgical Residency")
        ),
        AcademicProgram(
            id = "med_bpharm",
            shortName = "B.Pharm",
            fullTitle = "Bachelor of Pharmacy",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "4 Years",
            department = "Kharvel Subharti College of Pharmacy",
            description = "Foundational training in pharmaceutics, pharmacology, medicinal chemistry, and clinical pharmacy practice.",
            highlights = listOf("PCI Approved", "Formulation Labs", "Industry Internships")
        ),
        AcademicProgram(
            id = "med_mpharm",
            shortName = "M.Pharm",
            fullTitle = "Master of Pharmacy",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Kharvel Subharti College of Pharmacy",
            description = "Research-focused postgraduate pharmacy degree in Pharmaceutics, Pharmacology, and Pharmaceutical Quality Assurance.",
            highlights = listOf("Analytical Instrumentation", "Drug Discovery Research", "Dissertation")
        ),
        AcademicProgram(
            id = "med_bpt",
            shortName = "BPT",
            fullTitle = "Bachelor of Physiotherapy",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "4.5 Years",
            department = "Jyotirao Phule Subharti College of Physiotherapy",
            description = "Rehabilitation science covering orthopedics, neurology, sports physiotherapy, and cardiopulmonary therapy.",
            highlights = listOf("Hospital OPD Training", "Sports Rehab Clinic", "6-Month Clinical Internship")
        ),
        AcademicProgram(
            id = "med_bsc_nursing",
            shortName = "B.Sc Nursing",
            fullTitle = "Bachelor of Science in Nursing",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "4 Years",
            department = "Panna Dhai Maa Subharti Nursing College",
            description = "Evidence-based nursing education combining community health, critical care, surgical nursing, and midwifery.",
            highlights = listOf("INC Approved", "ICU & Ward Postings", "Simulation Skills Lab")
        ),
        AcademicProgram(
            id = "med_boptom",
            shortName = "B.Optom",
            fullTitle = "Bachelor of Optometry",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "4 Years",
            department = "Department of Paramedical Sciences",
            description = "Specialized training in visual optics, contact lenses, ocular diagnostics, and clinical vision care.",
            highlights = listOf("Ophthalmology Clinic", "Diagnostic Equipment", "1-Year Clinical Training")
        ),
        AcademicProgram(
            id = "med_bsc_mit",
            shortName = "B.Sc Medical Imaging Technology",
            fullTitle = "B.Sc in Medical Imaging Technology",
            faculty = CourseFaculty.MEDICINE_DENTAL_ALLIED,
            level = DegreeLevel.UG,
            duration = "3.5 Years",
            department = "Department of Paramedical Sciences",
            description = "Hands-on radiography and diagnostic imaging covering MRI, CT scan, ultrasound, and radiation safety protocols.",
            highlights = listOf("CT & MRI Suite Exposure", "Radiology Protocols", "Hospital Internship")
        ),

        // =========================================================================
        // 2. Engineering & Technology (B.Tech & M.Tech in 9 disciplines)
        // =========================================================================
        AcademicProgram(
            id = "eng_cse",
            shortName = "B.Tech & M.Tech — CSE",
            fullTitle = "Computer Science & Engineering",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Core computing program covering algorithms, cloud architectures, distributed systems, cybersecurity, and full-stack software engineering.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Cloud & DevOps Labs", "Active Coding Guild")
        ),
        AcademicProgram(
            id = "eng_it",
            shortName = "B.Tech & M.Tech — IT",
            fullTitle = "Information Technology",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Enterprise software systems, database engineering, network administration, web technologies, and information security.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Enterprise Systems", "Industry Projects")
        ),
        AcademicProgram(
            id = "eng_aiml",
            shortName = "B.Tech & M.Tech — AI & ML",
            fullTitle = "Artificial Intelligence & Machine Learning",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Deep learning, natural language processing, computer vision, generative AI systems, and scalable data pipelines.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Dedicated AI Studio", "Applied Research")
        ),
        AcademicProgram(
            id = "eng_aero",
            shortName = "B.Tech & M.Tech — Aerospace",
            fullTitle = "Aerospace Engineering",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Aerodynamics, propulsion systems, avionics, flight mechanics, and UAV design with computational fluid dynamics labs.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Wind Tunnel & CAD", "UAV Prototyping")
        ),
        AcademicProgram(
            id = "eng_food",
            shortName = "B.Tech & M.Tech — Food Technology",
            fullTitle = "Food Technology",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Food processing, preservation engineering, nutritional chemistry, packaging innovation, and FSSAI quality assurance.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Pilot Processing Plant", "Quality Testing Lab")
        ),
        AcademicProgram(
            id = "eng_ece",
            shortName = "B.Tech & M.Tech — ECE",
            fullTitle = "Electronics & Communication Engineering",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "VLSI design, embedded IoT systems, digital signal processing, wireless 5G communication, and robotics hardware.",
            highlights = listOf("B.Tech & M.Tech Tracks", "VLSI & IoT Labs", "Signal Processing")
        ),
        AcademicProgram(
            id = "eng_eee",
            shortName = "B.Tech & M.Tech — EEE",
            fullTitle = "Electrical & Electronics Engineering",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Power systems, renewable energy grids, electric vehicles, power electronics, and industrial control automation.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Smart Grid Lab", "Power Systems Studio")
        ),
        AcademicProgram(
            id = "eng_mech",
            shortName = "B.Tech & M.Tech — Mechanical",
            fullTitle = "Mechanical Engineering",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Thermal engineering, CAD/CAM manufacturing, mechatronics, automotive dynamics, and robotics design.",
            highlights = listOf("B.Tech & M.Tech Tracks", "CNC & Robotics Workshop", "Thermal Labs")
        ),
        AcademicProgram(
            id = "eng_civil",
            shortName = "B.Tech & M.Tech — Civil",
            fullTitle = "Civil Engineering",
            faculty = CourseFaculty.ENGINEERING_TECHNOLOGY,
            level = DegreeLevel.UG_PG,
            duration = "B.Tech: 4 Yrs • M.Tech: 2 Yrs",
            department = "Subharti Institute of Technology & Engineering (SITE)",
            description = "Structural analysis, geotechnical engineering, transportation infrastructure, smart urban planning, and sustainable construction.",
            highlights = listOf("B.Tech & M.Tech Tracks", "Structural Testing Lab", "GIS & Surveying")
        ),

        // =========================================================================
        // 3. Management & Commerce (6 programs)
        // =========================================================================
        AcademicProgram(
            id = "mgmt_bba",
            shortName = "BBA",
            fullTitle = "Bachelor of Business Administration",
            faculty = CourseFaculty.MANAGEMENT_COMMERCE,
            level = DegreeLevel.UG,
            duration = "3 Years",
            department = "Acharya Vishnu Gupt Subharti College of Management & Commerce",
            description = "Undergraduate business foundation spanning marketing, finance, human resources, entrepreneurship, and business analytics.",
            highlights = listOf("Case Study Pedagogy", "Corporate Internships", "Startup Incubation")
        ),
        AcademicProgram(
            id = "mgmt_mba",
            shortName = "MBA",
            fullTitle = "Master of Business Administration",
            faculty = CourseFaculty.MANAGEMENT_COMMERCE,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Acharya Vishnu Gupt Subharti College of Management & Commerce",
            description = "Dual-specialization management program in Finance, Marketing, HR, Healthcare Management, Operations, and International Business.",
            highlights = listOf("Dual Specializations", "Industry Mentors", "Summer Placement")
        ),
        AcademicProgram(
            id = "mgmt_bcom",
            shortName = "B.Com",
            fullTitle = "Bachelor of Commerce",
            faculty = CourseFaculty.MANAGEMENT_COMMERCE,
            level = DegreeLevel.UG,
            duration = "3 Years",
            department = "Acharya Vishnu Gupt Subharti College of Management & Commerce",
            description = "Core commerce curriculum covering financial accounting, corporate law, taxation, banking, and auditing.",
            highlights = listOf("Accounting & GST", "Banking Foundations", "Tally & FinTech")
        ),
        AcademicProgram(
            id = "mgmt_bcom_hons",
            shortName = "B.Com (Hons)",
            fullTitle = "Bachelor of Commerce (Honours)",
            faculty = CourseFaculty.MANAGEMENT_COMMERCE,
            level = DegreeLevel.UG,
            duration = "3 / 4 Years (NEP)",
            department = "Acharya Vishnu Gupt Subharti College of Management & Commerce",
            description = "In-depth honours curriculum in corporate finance, investment management, forensic accounting, and quantitative economics.",
            highlights = listOf("Honours Research Track", "CFA/CA Synergy", "Financial Modeling")
        ),
        AcademicProgram(
            id = "mgmt_mcom",
            shortName = "M.Com",
            fullTitle = "Master of Commerce",
            faculty = CourseFaculty.MANAGEMENT_COMMERCE,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Acharya Vishnu Gupt Subharti College of Management & Commerce",
            description = "Advanced postgraduate commerce degree focusing on strategic accounting, corporate governance, and economic research.",
            highlights = listOf("Research Dissertation", "NET/JRF Alignment", "Corporate Taxation")
        ),
        AcademicProgram(
            id = "mgmt_bhmct",
            shortName = "BHMCT",
            fullTitle = "Bachelor of Hotel Management & Catering Technology",
            faculty = CourseFaculty.MANAGEMENT_COMMERCE,
            level = DegreeLevel.UG,
            duration = "4 Years",
            department = "Bhikaji Cama Subharti College of Hotel Management",
            description = "Hospitality leadership combining culinary arts, front-office operations, food & beverage management, and luxury tourism.",
            highlights = listOf("Training Kitchens", "5-Star Internships", "Hospitality Suites")
        ),

        // =========================================================================
        // 4. Science & Computer Applications (10 programs)
        // =========================================================================
        AcademicProgram(
            id = "sci_bca",
            shortName = "BCA",
            fullTitle = "Bachelor of Computer Applications",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG,
            duration = "3 Years",
            department = "Department of Computer Applications",
            description = "Application-focused software degree in Kotlin, Python, web engineering, cloud deployment, and database design.",
            highlights = listOf("Project-Based Learning", "Modern Coding Labs", "Industry Certifications")
        ),
        AcademicProgram(
            id = "sci_mca",
            shortName = "MCA",
            fullTitle = "Master of Computer Applications",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Department of Computer Applications",
            description = "Postgraduate software architecture, distributed computing, AI engineering, and full-semester industry capstone.",
            highlights = listOf("Enterprise Architecture", "Full-Sem Capstone", "Placement Support")
        ),
        AcademicProgram(
            id = "sci_biotech",
            shortName = "B.Sc & M.Sc — Biotechnology",
            fullTitle = "Biotechnology",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Molecular biology, genetic engineering, bioinformatics, bioprocess technology, and cellular research.",
            highlights = listOf("B.Sc & M.Sc Tracks", "PCR & Genomics Lab", "Research Projects")
        ),
        AcademicProgram(
            id = "sci_agri",
            shortName = "B.Sc & M.Sc — Agriculture",
            fullTitle = "Agriculture Sciences",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc (Hons): 4 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Agronomy, soil science, sustainable crop protection, agri-business management, and modern precision farming.",
            highlights = listOf("B.Sc & M.Sc Tracks", "Experimental Farms", "RAWE Field Training")
        ),
        AcademicProgram(
            id = "sci_forensic",
            shortName = "B.Sc & M.Sc — Forensic Science",
            fullTitle = "Forensic Science",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Crime scene investigation, forensic toxicology, DNA profiling, digital forensics, and questioned document examination.",
            highlights = listOf("B.Sc & M.Sc Tracks", "Mock Crime Scene Lab", "Cyber Forensics")
        ),
        AcademicProgram(
            id = "sci_math",
            shortName = "B.Sc & M.Sc — Mathematics",
            fullTitle = "Mathematics",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Pure and applied mathematics spanning real analysis, linear algebra, differential equations, and computational modeling.",
            highlights = listOf("B.Sc & M.Sc Tracks", "MATLAB & R Computing", "Data Analytics Ready")
        ),
        AcademicProgram(
            id = "sci_physics",
            shortName = "B.Sc & M.Sc — Physics",
            fullTitle = "Physics",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Quantum mechanics, solid-state physics, optics, electronics, and experimental instrumentation research.",
            highlights = listOf("B.Sc & M.Sc Tracks", "Optics & Laser Lab", "Materials Research")
        ),
        AcademicProgram(
            id = "sci_chem",
            shortName = "B.Sc & M.Sc — Chemistry",
            fullTitle = "Chemistry",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Organic, inorganic, physical, and analytical chemistry with modern spectroscopy and green synthesis labs.",
            highlights = listOf("B.Sc & M.Sc Tracks", "Spectroscopy Suite", "Industrial Chemistry")
        ),
        AcademicProgram(
            id = "sci_zoology",
            shortName = "B.Sc & M.Sc — Zoology",
            fullTitle = "Zoology",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Animal physiology, biodiversity conservation, entomology, genetics, and wildlife ecology field studies.",
            highlights = listOf("B.Sc & M.Sc Tracks", "Bioscience Museum", "Ecology Fieldwork")
        ),
        AcademicProgram(
            id = "sci_micro",
            shortName = "B.Sc & M.Sc — Microbiology",
            fullTitle = "Microbiology",
            faculty = CourseFaculty.SCIENCE_COMPUTER_APPS,
            level = DegreeLevel.UG_PG,
            duration = "B.Sc: 3 Yrs • M.Sc: 2 Yrs",
            department = "Keral Verma Subharti College of Science",
            description = "Medical, industrial, and environmental microbiology covering immunology, virology, and fermentation technology.",
            highlights = listOf("B.Sc & M.Sc Tracks", "Biosafety Culture Lab", "Clinical Diagnostics")
        ),

        // =========================================================================
        // 5. Arts, Law & Education (10 programs)
        // =========================================================================
        AcademicProgram(
            id = "ale_ba",
            shortName = "B.A.",
            fullTitle = "Bachelor of Arts",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.UG,
            duration = "3 Years",
            department = "Faculty of Arts & Social Sciences",
            description = "Multidisciplinary humanities program covering English, History, Political Science, Sociology, Economics, and Psychology.",
            highlights = listOf("NEP Multidisciplinary", "Civil Services Foundation", "Seminar Series")
        ),
        AcademicProgram(
            id = "ale_ma",
            shortName = "M.A.",
            fullTitle = "Master of Arts",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Faculty of Arts & Social Sciences",
            description = "Postgraduate humanities and social sciences specialization with research methodology and dissertation.",
            highlights = listOf("Multiple Disciplines", "Research Seminars", "Academic Mentorship")
        ),
        AcademicProgram(
            id = "ale_ballb",
            shortName = "B.A. LL.B",
            fullTitle = "Integrated Bachelor of Arts & Bachelor of Laws",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.INTEGRATED,
            duration = "5 Years",
            department = "Sardar Patel Subharti Institute of Law",
            description = "BCI-approved integrated legal education uniting constitutional law, corporate jurisprudence, criminal law, and moot court advocacy.",
            highlights = listOf("BCI Approved", "Dedicated Moot Court", "Legal Aid Clinics")
        ),
        AcademicProgram(
            id = "ale_bed",
            shortName = "B.Ed",
            fullTitle = "Bachelor of Education",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.UG,
            duration = "2 Years",
            department = "Faculty of Education",
            description = "NCTE-recognized teacher preparation focusing on modern pedagogy, inclusive classrooms, and school teaching practicums.",
            highlights = listOf("NCTE Recognized", "School Internships", "EdTech Pedagogy")
        ),
        AcademicProgram(
            id = "ale_med",
            shortName = "M.Ed",
            fullTitle = "Master of Education",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Faculty of Education",
            description = "Postgraduate study in educational leadership, curriculum design, teacher education, and pedagogical research.",
            highlights = listOf("NCTE Recognized", "Curriculum Research", "Leadership Track")
        ),
        AcademicProgram(
            id = "ale_bped",
            shortName = "B.P.Ed",
            fullTitle = "Bachelor of Physical Education",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.UG,
            duration = "2 Years",
            department = "Department of Physical Education",
            description = "Sports science, coaching methodology, exercise physiology, and athletic administration with stadium training.",
            highlights = listOf("NCTE Approved", "Campus Sports Complex", "Athletic Coaching")
        ),
        AcademicProgram(
            id = "ale_bpes",
            shortName = "BPES",
            fullTitle = "Bachelor of Physical Education & Sports",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.UG,
            duration = "3 Years",
            department = "Department of Physical Education",
            description = "Undergraduate program in sports management, biomechanics, yoga wellness, and athletic fitness conditioning.",
            highlights = listOf("Track & Field Arena", "Sports Nutrition", "Fitness Training")
        ),
        AcademicProgram(
            id = "ale_bjmc",
            shortName = "BJMC",
            fullTitle = "Bachelor of Journalism & Mass Communication",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.UG,
            duration = "3 Years",
            department = "Ganesh Shankar Vidyarthi Subharti Department of Journalism",
            description = "Broadcast journalism, digital media production, documentary filmmaking, public relations, and print reporting.",
            highlights = listOf("TV & Radio Studio", "Campus Newsroom", "Media Internships")
        ),
        AcademicProgram(
            id = "ale_mjmc",
            shortName = "MJMC",
            fullTitle = "Master of Journalism & Mass Communication",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Ganesh Shankar Vidyarthi Subharti Department of Journalism",
            description = "Advanced media production, strategic corporate communication, investigative journalism, and media research.",
            highlights = listOf("Production PCR Studio", "Documentary Capstone", "Editorial Mentorship")
        ),
        AcademicProgram(
            id = "ale_blis",
            shortName = "B.Lib.I.Sc",
            fullTitle = "Bachelor of Library & Information Science",
            faculty = CourseFaculty.ARTS_LAW_EDUCATION,
            level = DegreeLevel.UG,
            duration = "1 Year",
            department = "Raja Kunwar Singh Subharti Department of Library Science",
            description = "Modern archival curation, digital repositories, metadata cataloging, and knowledge resource management.",
            highlights = listOf("Digital Library Systems", "Information Retrieval", "Central Library Practicum")
        ),

        // =========================================================================
        // 6. Design, Fine Arts & Performing Arts (5 programs)
        // =========================================================================
        AcademicProgram(
            id = "des_bdes_mdes",
            shortName = "B.Des & M.Des",
            fullTitle = "Bachelor & Master of Design",
            faculty = CourseFaculty.DESIGN_FINE_PERFORMING,
            level = DegreeLevel.UG_PG,
            duration = "B.Des: 4 Yrs • M.Des: 2 Yrs",
            department = "Nandlal Bose Subharti College of Fine Arts & Fashion Design",
            description = "Studio-led programs in Fashion Design, Interior Design, Textile Innovation, Communication Design, and Animation.",
            highlights = listOf("B.Des & M.Des Tracks", "Fashion & CAD Studios", "Annual Design Showcase")
        ),
        AcademicProgram(
            id = "des_bfa",
            shortName = "BFA",
            fullTitle = "Bachelor of Fine Arts",
            faculty = CourseFaculty.DESIGN_FINE_PERFORMING,
            level = DegreeLevel.UG,
            duration = "4 Years",
            department = "Nandlal Bose Subharti College of Fine Arts & Fashion Design",
            description = "Visual arts training in Painting, Sculpture, Applied Arts, Printmaking, and Contemporary Art History.",
            highlights = listOf("Sculpture & Painting Studios", "Gallery Exhibitions", "Portfolio Critique")
        ),
        AcademicProgram(
            id = "des_mfa",
            shortName = "MFA",
            fullTitle = "Master of Fine Arts",
            faculty = CourseFaculty.DESIGN_FINE_PERFORMING,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Nandlal Bose Subharti College of Fine Arts & Fashion Design",
            description = "Master studio practice developing original visual art portfolios, curatorial theory, and exhibition practice.",
            highlights = listOf("Solo Exhibition Thesis", "Master Artist Mentors", "Art Criticism")
        ),
        AcademicProgram(
            id = "des_bpa",
            shortName = "BPA",
            fullTitle = "Bachelor of Performing Arts",
            faculty = CourseFaculty.DESIGN_FINE_PERFORMING,
            level = DegreeLevel.UG,
            duration = "3 / 4 Years",
            department = "Department of Performing Arts",
            description = "Classical & contemporary training in Kathak, Hindustani Vocal, Instrumental Music, and Theatre Arts.",
            highlights = listOf("Stage Rehearsal Halls", "Classical & Theatre Tracks", "Live Recitals")
        ),
        AcademicProgram(
            id = "des_mpa",
            shortName = "MPA",
            fullTitle = "Master of Performing Arts",
            faculty = CourseFaculty.DESIGN_FINE_PERFORMING,
            level = DegreeLevel.PG,
            duration = "2 Years",
            department = "Department of Performing Arts",
            description = "Postgraduate artistic mastery in musicology, choreography, dramatic production, and stage performance.",
            highlights = listOf("Concert Recitals", "Performance Research", "Guru-Shishya Mentorship")
        )
    )
}
