package com.example.consultdoctor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import net.sourceforge.jFuzzyLogic.FIS;
import net.sourceforge.jFuzzyLogic.FunctionBlock;
import net.sourceforge.jFuzzyLogic.rule.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DiagnosisActivity extends AppCompatActivity {

    String[] diagnostic_questions = {"Are you having a headache?\n","Are you having body pains?\n",
            "Are you vomiting?\n","Are you experiencing weakness in your body?\n","What of Fever?\n",
    "Do you experience pains in your stomach?\n","Do you go to toilet frequently?\n",
            "Do you have difficulty in defecating?\n","Loss of Appetite?\n","Sometimes do you feel like vomiting?\n",
    "Do you have rashes on your skin?\n"};

    String[] symptom_list = {"headache","body pains",
            "vomiting","Fatigue","Fever",
            "Abdominal Pain","Diarrhea",
            "Constipation","Loss of Appetite","Nausea",
            "Rash"};

    TextView question_display, low, moderate, severe;
    int index;
    List <Diagnostics> symptom_values;

        @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
            if (getSupportActionBar() != null) {
                getSupportActionBar().hide();
            }
        setContentView(R.layout.activity_diagnosis);
        question_display = findViewById(R.id.question);
        low = findViewById(R.id.low);
        moderate = findViewById(R.id.moderate);
        severe = findViewById(R.id.severe);

        askQuestions(diagnostic_questions);

    }

    public void askQuestions(String[] question){
            int len = question.length;
//            Toast.makeText(this,""+len,Toast.LENGTH_LONG).show();
            index = 0;
            symptom_values = new ArrayList<Diagnostics>();
            question_display.setText(question[index]);

            low.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(index < len) {
                        System.out.println(index);

                        question_display.setText(question[index]);

                        Diagnostics diagnostics = new Diagnostics(symptom_list[index],0);
                        symptom_values.add(diagnostics);
                        index++;
                    }else{
                        analysis();
                    }
                }
            });

            moderate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(index < len) {
//                        System.out.println(index);

                        question_display.setText(question[index]);

                        Diagnostics diagnostics = new Diagnostics(symptom_list[index],1);
                        symptom_values.add(diagnostics);

                        index++;
                    }else{
                        analysis();
                    }
                }
            });

            severe.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(index < len) {
//                        System.out.println(index);

                        question_display.setText(question[index]);

                        Diagnostics diagnostics = new Diagnostics(symptom_list[index],2);
                        symptom_values.add(diagnostics);
                        index++;
                    }else{
                        analysis();
                    }
                }
            });
    }

    public void analysis(){
        int headache =  symptom_values.get(0).getValues();
        int body_pains =  symptom_values.get(1).getValues();
        int vomiting =  symptom_values.get(2).getValues();
        int fatigue =  symptom_values.get(3).getValues();
        int fever =  symptom_values.get(4).getValues();
        int abdominal_pain =  symptom_values.get(5).getValues();
        int diarrhea =  symptom_values.get(6).getValues();
        int loss_of_appetite =  symptom_values.get(7).getValues();
        int nausea =  symptom_values.get(8).getValues();
        int rash =  symptom_values.get(9).getValues();

//        if(fever==2 &&  headache==2 && (body_pains==2 || body_pains==1) && (vomiting==2 || vomiting==1 ||vomiting==0)
//                && rash==0 && fatigue==0 && abdominal_pain==0 && diarrhea==0 && loss_of_appetite==0 && nausea==0){
//
//        } else
        if ((headache == 2 || headache == 1 ) && (body_pains == 2 || body_pains == 1) && (vomiting == 2 || vomiting ==1)
                && (fatigue == 2 || fatigue ==1 ) && (fever == 2 || fever == 1) && (abdominal_pain == 2 || abdominal_pain == 1)
                && (loss_of_appetite == 2 || loss_of_appetite == 1)) {

            Intent intent = new Intent(this,ResultActivity.class);
            intent.putExtra("malariaProbability","very high");
            intent.putExtra("typhoidProbability","very high");
            startActivity(intent);

        } else if ((headache == 1 || headache == 0 ) && (body_pains == 1 || body_pains == 0) && (vomiting == 0 || vomiting ==1)
                && (fatigue == 0 || fatigue ==1 ) && (fever == 0 || fever == 1) && (abdominal_pain == 0 || abdominal_pain == 1)
                && (loss_of_appetite == 0 || loss_of_appetite == 1)) {

                Intent intent = new Intent(this,ResultActivity.class);
                intent.putExtra("malariaProbability"," mild");
                intent.putExtra("typhoidProbability"," mild");
                startActivity(intent);

        } else if ((headache == 2 || headache == 1 ) && (body_pains == 2 ||body_pains == 1 || body_pains == 0)
                && (vomiting == 0 || vomiting ==1)
                && (fatigue == 0 || fatigue ==1 ) && (fever == 2 ||fever == 0 || fever == 1) && (abdominal_pain == 0 || abdominal_pain == 1)
                && (loss_of_appetite == 0 || loss_of_appetite == 1)) {

                Intent intent = new Intent(this,ResultActivity.class);
                intent.putExtra("malariaProbability"," high");
                intent.putExtra("typhoidProbability"," mild");
                startActivity(intent);

        } else if ((headache == 2 ||headache == 1 || headache == 0 ) && (body_pains == 1 || body_pains == 0) && (vomiting == 2 || vomiting == 0 || vomiting ==1)
                && (fatigue == 2 || fatigue == 0 || fatigue ==1 ) && (fever == 2 || fever == 0 || fever == 1) && (abdominal_pain == 2 || abdominal_pain == 0 || abdominal_pain == 1)
                && (loss_of_appetite == 2 || loss_of_appetite == 0 || loss_of_appetite == 1) && (diarrhea == 2 || diarrhea == 0 || diarrhea == 1)
                && (nausea == 2 || nausea == 0 || nausea == 1) && (rash == 2 || rash == 0 || rash == 1))   {

                    Intent intent = new Intent(this,ResultActivity.class);
                    intent.putExtra("malariaProbability"," mild");
                    intent.putExtra("typhoidProbability"," very high");
                    startActivity(intent);

        }  else {
            Intent intent = new Intent(this,ResultActivity.class);
            intent.putExtra("malariaProbability"," high");
            intent.putExtra("typhoidProbability"," high");
            startActivity(intent);
        }




    }

    public boolean doesFileExist(String filePath) {
        File file = new File(filePath);

        // Check if the file exists
        return file.exists();
    }

    public void analyze(){
        String fileName = "medical_diagnosis.fcl";
//        String fileName = "tipper.fcl";
        File file = new File(fileName);
        if(!file.exists()){
            Toast.makeText(this,"Can't load file: ",Toast.LENGTH_LONG).show();
            return;
        }


//        if( fis == null ) {
//            System.err.println("Can't load file: '" + fileName + "'");
//            Toast.makeText(this,"Can't load file: ",Toast.LENGTH_LONG).show();
//            return;
//        }


        FIS fis = FIS.load(fileName,true);
        FunctionBlock functionBlock = fis.getFunctionBlock("medical_diagnosis");

        for (Diagnostics item : symptom_values) {
            functionBlock.setVariable(item.getSymptom(), item.getValues());
        }

        double malariaProbability = functionBlock.getVariable("malaria_probability").defuzzify();
        double typhoidProbability = functionBlock.getVariable("typhoid_probability").defuzzify();

        System.out.println("Malaria Probability: " + malariaProbability);
        System.out.println("Typhoid Probability: " + typhoidProbability);

        Intent intent = new Intent(this,ResultActivity.class);
        intent.putExtra("malariaProbability",malariaProbability);
        intent.putExtra("typhoidProbability",typhoidProbability);
        startActivity(intent);
    }


}