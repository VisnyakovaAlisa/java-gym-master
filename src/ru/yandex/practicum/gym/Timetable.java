package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    Comparator<TimeOfDay> comparator = new Comparator<TimeOfDay>() {
        @Override
        public int compare(TimeOfDay o1, TimeOfDay o2) {
            if (o1.getHours() == o2.getHours()){
                return o1.getMinutes() - o2.getMinutes();
            }
            else{
                return o1.getHours() - o2.getHours();
            }
        }
    };
    private HashMap<DayOfWeek,TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        if (!timetable.containsKey(day)){
            TreeMap<TimeOfDay, List<TrainingSession>> timeTable = new TreeMap<>(comparator);
            List<TrainingSession> listTrainingSession = new ArrayList<>();
            listTrainingSession.add(trainingSession);
            timeTable.put(time, listTrainingSession);
            timetable.put(day,timeTable);
        }
        else{
            TreeMap<TimeOfDay, List<TrainingSession>> timeTable = timetable.get(day);
            if (timeTable.containsKey(time)){
                List<TrainingSession> listTrainingSession = timeTable.get(time);
                listTrainingSession.add(trainingSession);
            }
            else{
                List<TrainingSession> listTrainingSession = new ArrayList<>();
                listTrainingSession.add(trainingSession);
                timeTable.put(time, listTrainingSession);
            }
        }

    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayofWeek){
        if (timetable.containsKey(dayofWeek)){
            TreeMap<TimeOfDay, List<TrainingSession>> timeTable = timetable.get(dayofWeek);
            return timeTable;
        }
        else{
            TreeMap<TimeOfDay, List<TrainingSession>> timeTable = new TreeMap<>(comparator);
            return timeTable;
        }
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayofWeek, TimeOfDay timeOfDay) {
        if (timetable.containsKey(dayofWeek)){
            TreeMap<TimeOfDay, List<TrainingSession>> timeTable = timetable.get(dayofWeek);
            if (timeTable.containsKey(timeOfDay)){
                List<TrainingSession> listTrainingSession = timeTable.get(timeOfDay);
                return listTrainingSession;
            }
            else{
                List<TrainingSession> listTrainingSession = new ArrayList<>();
                return listTrainingSession;
            }

        }
        else{
            List<TrainingSession> listTrainingSession = new ArrayList<>();
            return listTrainingSession;
        }
    }
    public List<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> counterTrainings = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> day : timetable.values()) {
            for (List<TrainingSession> list : day.values()) {
                for (TrainingSession training : list) {
                    if (counterTrainings.containsKey(training.getCoach())) {
                        Integer count = counterTrainings.get(training.getCoach()) + 1;
                        counterTrainings.put(training.getCoach(), count);
                    } else {
                        counterTrainings.put(training.getCoach(), 1);
                    }
                }
            }
        }

        List<CounterOfTrainings> counters = new ArrayList<>();

        for (Map.Entry<Coach, Integer> entry : counterTrainings.entrySet()) {
            CounterOfTrainings counterOfTraining = new CounterOfTrainings(
                    entry.getKey(), entry.getValue());
            counters.add(counterOfTraining);
        }
        Comparator<CounterOfTrainings> comparatorForList = new Comparator<CounterOfTrainings>() {
            @Override
            public int compare(CounterOfTrainings o1, CounterOfTrainings o2) {
               return o2.getCount() - o1.getCount();
            }
        };
        counters.sort(comparatorForList);
        return counters;
    }
}
