package com.example.exemplomanha.ui.cadastros;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import com.example.exemplomanha.R;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CadastroPessoaFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CadastroPessoaFragment extends Fragment {

    private TextInputEditText etData;
    private EditText resultadoUsuario, resultadoBanco;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public CadastroPessoaFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CadastroPessoaFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CadastroPessoaFragment newInstance(String param1, String param2) {
        CadastroPessoaFragment fragment = new CadastroPessoaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cadastro_pessoa, container, false);

        etData = view.findViewById(R.id.etData);
        resultadoBanco = view.findViewById(R.id.resultadoBanco);
        resultadoUsuario = view.findViewById(R.id.resultadoUsuario);

        // Configura o Material Date Picker
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText(R.string.hint_selecione_data)
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        etData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datePicker.show(getParentFragmentManager(), "DATE_PICKER");
            }
        });

        datePicker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
            @Override
            public void onPositiveButtonClick(Long selection) {
                // Formata a data para o usuário (pt-BR)
                SimpleDateFormat sdfUsuario = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                sdfUsuario.setTimeZone(TimeZone.getTimeZone("UTC"));
                String dataUsuario = sdfUsuario.format(selection);
                
                // Formata a data para o banco (ISO 8601)
                SimpleDateFormat sdfBanco = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                sdfBanco.setTimeZone(TimeZone.getTimeZone("UTC"));
                String dataBanco = sdfBanco.format(selection);

                etData.setText(dataUsuario);
                resultadoUsuario.setText(getString(R.string.label_data) + dataUsuario);
                resultadoBanco.setText(getString(R.string.label_data_bd) + dataBanco);
            }
        });

        return view;
    }
}