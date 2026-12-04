package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

@Tag(name = "Recherche de réservations", description = "Recherches par méthodes dérivées Spring Data JPA")
@RestController
@RequestMapping("/reservations/recherche")
@RequiredArgsConstructor
public class ReservationRechercheController {

    private final IReservationService reservationService;

    @Operation(summary = "Scénario 14 : réservations dont la date de début est postérieure à une date")
    @GetMapping("/debut-apres")
    public List<ReservationResponseDto> debutApres(
            @Parameter(description = "Date au format AAAA-MM-JJ")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutApres(date);
    }
}