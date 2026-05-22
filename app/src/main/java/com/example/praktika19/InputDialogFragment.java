package com.example.praktika19;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class InputDialogFragment extends DialogFragment {

    public interface OnInputListener {
        void onInput(String text);
    }

    private OnInputListener listener;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        final EditText input = new EditText(getActivity());
        input.setHint("Введите текст...");

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Передача данных")
                .setView(input)
                .setPositiveButton("Отправить", (dialog, which) -> {
                    String result = input.getText().toString();
                    if (listener != null) {
                        listener.onInput(result);
                    }
                })
                .setNegativeButton("Отмена", null);
        return builder.create();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnInputListener) {
            listener = (OnInputListener) context;
        } else {
            throw new ClassCastException(context.toString() + " должен реализовать OnInputListener");
        }
    }
}