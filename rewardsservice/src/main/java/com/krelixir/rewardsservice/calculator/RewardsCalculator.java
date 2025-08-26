package com.krelixir.rewardsservice.calculator;


import com.krelixir.rewardsservice.dto.Breakdown;
import com.krelixir.rewardsservice.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RewardsCalculator {
    private static final int HOTEL_POINTS_PER_NIGHT = 10;
    private static final int RESTAURANT_POINTS_PER_RES = 5;

    public Breakdown calculateBreakdown(List<StayTransaction> stays,
                                        List<ReservationTransaction> reservations,
                                        List<CasinoTransaction> casinos,
                                        boolean includeDetails) {
        int hotelPoints = 0;
        List<EntityDetail> hd = new ArrayList<>();
        for (StayTransaction s : stays) {
            int pts = s.nights() * HOTEL_POINTS_PER_NIGHT;
            hotelPoints += pts;
            if (includeDetails) hd.add(new EntityDetail(s.stayId(), s.nights(), pts));
        }

        int restaurantPoints = 0;
        List<EntityDetail> rd = new ArrayList<>();
        for (ReservationTransaction r : reservations) {
            restaurantPoints += RESTAURANT_POINTS_PER_RES;
            if (includeDetails) rd.add(new EntityDetail(r.reservationId(), 1, RESTAURANT_POINTS_PER_RES));
        }

        int casinoPoints = 0;
        List<EntityDetail> cd = new ArrayList<>();
        for (CasinoTransaction c : casinos) {
            int pts = (int) Math.floor(c.amount() / 10.0);
            casinoPoints += pts;
            if (includeDetails) cd.add(new EntityDetail(c.txnId(), (int) c.amount(), pts));
        }

        Breakdown b = new Breakdown();
        b.setHotelsPoints(hotelPoints);
        b.setHotelsDetails(hd);
        b.setRestaurantsPoints(restaurantPoints);
        b.setRestaurantsDetails(rd);
        b.setCasinosPoints(casinoPoints);
        b.setCasinosDetails(cd);
        b.setTotalPoints(hotelPoints + restaurantPoints + casinoPoints);
        return b;
    }
}
