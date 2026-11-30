package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;

@Service
public class ReservationServiceImpl extends GenericServiceImpl<Reservation, Long> implements IReservationService {

    public ReservationServiceImpl(ReservationRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Reservation";
    }

    @Override
    protected Long getId(Reservation entity) {
        return entity.getIdReservation();
    }

    @Override
    protected void setFields(Reservation source, Reservation target) {
        target.setDateDebut(source.getDateDebut());
        target.setDateFin(source.getDateFin());
        target.setDateReservation(source.getDateReservation());
        target.setStatut(source.getStatut());
    }

    @Override
    public boolean check(Reservation e, boolean isNew) {
        return e.getDateDebut() != null
                && e.getDateFin() != null
                && !e.getDateFin().isBefore(e.getDateDebut())
                && e.getDateReservation() != null
                && e.getStatut() != null;
    }
}
