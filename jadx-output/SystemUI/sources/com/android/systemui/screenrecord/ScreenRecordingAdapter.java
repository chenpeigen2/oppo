package com.android.systemui.screenrecord;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingAdapter extends ArrayAdapter {
    public LinearLayout mSelectedInternal;
    public LinearLayout mSelectedMic;
    public LinearLayout mSelectedMicAndInternal;

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        int iOrdinal = ((ScreenRecordingAudioSource) getItem(i)).ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? super.getDropDownView(i, view, viewGroup) : getOption(R.string.screenrecord_device_audio_and_mic_label, 0) : getOption(R.string.screenrecord_mic_label, 0) : getOption(R.string.screenrecord_device_audio_label, R.string.screenrecord_device_audio_description);
    }

    public final LinearLayout getOption(int i, int i2) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.screen_record_dialog_audio_source, (ViewGroup) null, false);
        ((TextView) linearLayout.findViewById(R.id.screen_recording_dialog_source_text)).setText(i);
        TextView textView = (TextView) linearLayout.findViewById(R.id.screen_recording_dialog_source_description);
        if (i2 != 0) {
            textView.setText(i2);
            return linearLayout;
        }
        textView.setVisibility(8);
        return linearLayout;
    }

    public final LinearLayout getSelected(int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.screen_record_dialog_audio_source_selected, (ViewGroup) null, false);
        ((TextView) linearLayout.findViewById(R.id.screen_recording_dialog_source_text)).setText(i);
        return linearLayout;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int iOrdinal = ((ScreenRecordingAudioSource) getItem(i)).ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? super.getView(i, view, viewGroup) : this.mSelectedMicAndInternal : this.mSelectedMic : this.mSelectedInternal;
    }
}
