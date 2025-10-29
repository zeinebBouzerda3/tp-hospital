package ma.zeineb.hospital.service;



import ma.zeineb.hospital.entities.Consultation;
import ma.zeineb.hospital.entities.Medecin;
import ma.zeineb.hospital.entities.Patient;
import ma.zeineb.hospital.entities.RendezVous;

public interface IHospitalService {
    Patient savePatient(Patient patient);
    Medecin saveMedecin(Medecin medecin);
    RendezVous saveRendezVous(RendezVous rendezVous);
    Consultation saveConsultation(Consultation consultation);
}

