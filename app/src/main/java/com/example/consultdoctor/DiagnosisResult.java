package com.example.consultdoctor;

public class DiagnosisResult {

    private String log;
    private String result;

    private String created_at;
    private long id;

    public DiagnosisResult(){

    }

    public void setLog(String log){
        this.log = log;
    }

    public void setResult(String result){
        this.result = result;

    }

    public void setCreated_at(String created_at){
        this.created_at = created_at;
    }

    public String getLog(){
        return this.log;
    }

    public String getResult(){
        return this.result;
    }
    public String getCreated_at(){
        return this.created_at;
    }



}
