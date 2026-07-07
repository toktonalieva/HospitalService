import db.Database;
import models.Department;
import models.Doctor;
import models.Gender;
import models.Hospital;
import service.impl.DepartmentImpl;
import service.impl.DoctorServiceImpl;
import service.impl.HospitalServiceImpl;
import service.impl.PatientServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Database database = new Database();
    HospitalServiceImpl hospitalService = new HospitalServiceImpl(database);
    DepartmentImpl departmentService = new DepartmentImpl(database);
    DoctorServiceImpl doctorService = new DoctorServiceImpl(database);
    PatientServiceImpl patientService = new PatientServiceImpl(database);
    Scanner scanner = new Scanner(System.in);
    while (true) {
        System.out.println("""
            1.Add Hospital
            2.Get All Hospitals
            3.Get Hospital By Id
            4.Delete Hospital
            5.Get Hospital By Address
            6.Add Department
            7.Get All Departments By Hospital
            8.Find Department By Name
            9.Update Department
            10.Delete Department
            11.Add Doctor
            12.Find Doctor By Id
            13.Update Doctor
            14.Delete Doctor
            15.Assign Doctors To Department
            16.Get All Doctors By Hospital
            17.Get All Doctors By Department
            18.Add Patient
            19.Add Patients To Hospital
            20.Get Patient By Id
            21.Update Patient
            22.Delete Patient
            23.Get Patients By Hospital
            24.Get Patients By Age
            25.Sort Patients By Age
            0.Exit
            """);
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> {
                System.out.print("Id: ");
                Long id = scanner.nextLong();
                scanner.nextLine();
                System.out.print("Hospital name: ");
                String name = scanner.nextLine();
                System.out.print("Address: ");
                String address = scanner.nextLine();
                Hospital hospital = new Hospital(id, name, address, new ArrayList<>(),new ArrayList<>(),
                        new ArrayList<>());
                System.out.println(hospitalService.addHospital(hospital));
            }

            case 2 -> System.out.println(hospitalService.getAllHospital());
            case 3 -> {
                System.out.print("Id: ");
                Long id = scanner.nextLong();
                System.out.println(hospitalService.findHospitalById(id));
            }
            case 4 -> {
                System.out.print("Id: ");
                Long id = scanner.nextLong();
                System.out.println(hospitalService.deleteHospitalById(id));
            }
            case 5 -> {
                scanner.nextLine();
                System.out.print("Address: ");
                String address = scanner.nextLine();
                System.out.println(hospitalService.getAllHospitalByAddress(address));
            }
            case 6 -> {
                System.out.print("Hospital Id: ");
                Long hospitalId = scanner.nextLong();
                System.out.print("Department Id: ");
                Long id = scanner.nextLong();
                scanner.nextLine();
                System.out.print("Department name: ");
                String name = scanner.nextLine();
                Department department = new Department(id, name, new ArrayList<>());
                System.out.println(departmentService.add(hospitalId, department));
            }
            case 7 -> {
                System.out.print("Hospital Id: ");
                Long id = scanner.nextLong();
                System.out.println(departmentService.getAllDepartmentByHospital(id));
            }
            case 8 -> {
                scanner.nextLine();
                System.out.print("Department name: ");
                String name = scanner.nextLine();
                System.out.println(departmentService.findDepartmentByName(name));
            }
            case 9 -> {
                System.out.print("Department Id: ");
                Long id = scanner.nextLong();
                scanner.nextLine();
                System.out.print("New name: ");
                String name = scanner.nextLine();
                Department department = new Department(id, name, new ArrayList<>());
                System.out.println(departmentService.updateById(id, department));
            }
            case 10 -> {
                System.out.print("Department Id: ");
                Long id = scanner.nextLong();
                departmentService.removeById(id);
                System.out.println("Department deleted");
            }
            case 11 -> {
                System.out.print("Hospital Id: ");
                Long hospitalId = scanner.nextLong();
                System.out.print("Doctor Id: ");
                Long id = scanner.nextLong();
                scanner.nextLine();
                System.out.print("First name: ");
                String firstName = scanner.nextLine();
                System.out.print("Last name: ");
                String lastName = scanner.nextLine();
                System.out.println("""
            1.MALE
            2.FEMALE
            """);
                int genderChoice = scanner.nextInt();
                Gender gender = switch (genderChoice) {
                    case 1 -> Gender.MALE;
                    default -> Gender.FEMALE;
                };
                System.out.print("Experience year: ");
                int experience = scanner.nextInt();
                Doctor doctor = new Doctor(
                        id,
                        firstName,
                        lastName,
                        gender,
                        experience);
                System.out.println(doctorService.add(hospitalId, doctor));
            }
            case 12 -> {
                System.out.print("Doctor Id: ");
                Long id = scanner.nextLong();
                System.out.println(doctorService.findDoctorById(id));
            }
            case 13 -> {
                System.out.print("Doctor Id: ");
                Long id = scanner.nextLong();
                scanner.nextLine();
                System.out.print("First name: ");
                String firstName = scanner.nextLine();
                System.out.print("Last name: ");
                String lastName = scanner.nextLine();
                System.out.println("""
            1.MALE
            2.FEMALE
            """);
                int genderChoice = scanner.nextInt();
                Gender gender = switch (genderChoice) {
                    case 1 -> Gender.MALE;
                    default -> Gender.FEMALE;
                };
                System.out.print("Experience year: ");
                int experience = scanner.nextInt();
                Doctor doctor = new Doctor(
                        id,
                        firstName,
                        lastName,
                        gender,
                        experience);
                System.out.println(doctorService.updateById(id, doctor));
            }
            case 14 -> {
                System.out.print("Doctor Id: ");
                Long id = scanner.nextLong();
                doctorService.removeById(id);
                System.out.println("Doctor deleted.");
            }
            case 15 -> {
                System.out.print("Department Id: ");
                Long departmentId = scanner.nextLong();
                System.out.print("How many doctors: ");
                int count = scanner.nextInt();
                List<Long> doctorIds = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    System.out.print("Doctor Id: ");
                    doctorIds.add(scanner.nextLong());
                }
                System.out.println(
                        doctorService.assignDoctorToDepartment(
                                departmentId,
                                doctorIds));
            }
            case 16 -> {
                System.out.print("Hospital Id: ");
                Long id = scanner.nextLong();
                System.out.println(
                        doctorService.getAllDoctorsByHospitalId(id));
            }
            case 17 -> {
                System.out.print("Department Id: ");
                Long id = scanner.nextLong();
                System.out.println(
                        doctorService.getAllDoctorsByDepartmentId(id));
            }}}}
