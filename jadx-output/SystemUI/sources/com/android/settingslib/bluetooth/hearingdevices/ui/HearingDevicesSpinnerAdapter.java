package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.window.reflection.WindowExtensionsConstants;
import com.android.settingslib.internal.resource.InternalResourceLoadImpl;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class HearingDevicesSpinnerAdapter extends ArrayAdapter {
    public final Context mContext;
    public int mSelectedPosition;

    public HearingDevicesSpinnerAdapter(Context context) {
        super(context, InternalResourceLoadImpl.getIdentifier(context, "hearing_devices_spinner_view", WindowExtensionsConstants.LAYOUT_PACKAGE), InternalResourceLoadImpl.getIdentifier(context, "hearing_devices_spinner_text", PictorialAppInfo.ID));
        setDropDownViewResource(InternalResourceLoadImpl.getIdentifier(context, "hearing_devices_spinner_dropdown_view", WindowExtensionsConstants.LAYOUT_PACKAGE));
        this.mContext = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        View dropDownView = super.getDropDownView(i, view, viewGroup);
        boolean z = i == this.mSelectedPosition;
        Context context = this.mContext;
        dropDownView.setBackgroundResource(z ? InternalResourceLoadImpl.getIdentifier(context, "hearing_devices_spinner_selected_background", PresentationLockIconView.DRAWABLE_DEF_TYPE) : InternalResourceLoadImpl.getIdentifier(context, "hearing_devices_spinner_unselected_background", PresentationLockIconView.DRAWABLE_DEF_TYPE));
        View viewFindViewById = dropDownView.findViewById(InternalResourceLoadImpl.getIdentifier(this.mContext, "hearing_devices_spinner_check_icon", PictorialAppInfo.ID));
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        TextView textView = (TextView) dropDownView.findViewById(InternalResourceLoadImpl.getIdentifier(this.mContext, "hearing_devices_spinner_text", PictorialAppInfo.ID));
        if (textView != null) {
            Context context2 = this.mContext;
            textView.setTextColor(context2.getColor(z ? InternalResourceLoadImpl.getIdentifier(context2, "materialColorOnPrimaryContainer", LauncherMessenger.KEY_COLOR) : InternalResourceLoadImpl.getIdentifier(context2, "materialColorOnSurface", LauncherMessenger.KEY_COLOR)));
        }
        return dropDownView;
    }

    public int getSelected() {
        return this.mSelectedPosition;
    }

    public void setSelected(int i) {
        this.mSelectedPosition = i;
        notifyDataSetChanged();
    }
}
