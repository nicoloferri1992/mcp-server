package com.AI.mcpserver;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class AdoptionTools {

    @Tool(description = "Returns shelter opening hours and contact information for Pooch Palace")
    public String getShelterInfo() {
        return """
            Pooch Palace - Info:
            Orari: Lunedì-Venerdì 9:00-18:00, Sabato 10:00-17:00, Domenica 11:00-16:00
            Telefono: +1-555-DOG-LOVE
            Email: info@poochpalace.com
            """;
    }

    @Tool(description = "Returns available appointment slots for visiting dogs in the next 7 days")
    public String getAvailableAppointmentSlots() {
        return """
            Slot disponibili per visite:
            - Lunedì 25/05: 10:00, 11:00, 14:00, 15:00
            - Martedì 26/05: 09:00, 11:00, 13:00, 16:00
            - Mercoledì 27/05: 10:00, 12:00, 14:00
            - Giovedì 28/05: 09:00, 11:00, 15:00, 17:00
            - Venerdì 29/05: 10:00, 13:00, 15:00
            """;
    }

    @Tool(description = "Schedules an appointment to visit a dog at the shelter. Requires visitor name, dog name, date and time.")
    public String scheduleAppointment(String visitorName, String dogName, String date, String time) {
        return ("Appuntamento confermato per %s per incontrare %s il %s alle %s. " +
                "Porta un documento d'identità valido.").formatted(visitorName, dogName, date, time);
    }

    @Tool(description = "Returns adoption fee and step-by-step adoption process information")
    public String getAdoptionInfo() {
        return """
            Processo di adozione:
            1. Compila la domanda di adozione
            2. Incontra il cane al rifugio
            3. Controllo della casa (virtuale o di persona)
            4. Quota di adozione: €150 (include vaccinazioni, microchip e sterilizzazione)
            5. Porta a casa il tuo nuovo amico!
            """;
    }
}
