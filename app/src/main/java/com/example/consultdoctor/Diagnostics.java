package com.example.consultdoctor;

public class Diagnostics {
    private String symptom;
    private int values;

    public Diagnostics(String symptom, int values){
        setSymptom(symptom);
        setValues(values);
    }

    public void setSymptom(String symptom) {
        this.symptom = symptom;
    }

    public void setValues(int values) {
        this.values = values;
    }

    public String getSymptom() {
        return symptom;
    }

    public int getValues() {
        return values;
    }
}
