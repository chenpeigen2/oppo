package com.android.settingslib.users;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.android.settingslib.internal.resource.InternalResLoader;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class UserCreatingDialog extends AlertDialog {
    public UserCreatingDialog(Context context, boolean z) {
        super(context, ((Integer) InternalResLoader.getInternalResId(context, "com.android.internal.R.style.Theme_DeviceDefault_Light_Dialog_Alert")).intValue());
        setCancelable(false);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.user_creation_progress_dialog, (ViewGroup) null);
        String string = getContext().getString(z ? R.string.creating_new_guest_dialog_message : R.string.creating_new_user_dialog_message);
        viewInflate.setAccessibilityPaneTitle(string);
        ((TextView) viewInflate.findViewById(R.id.message)).setText(string);
        setView(viewInflate);
        getWindow().setType(2010);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.privateFlags = 272;
        getWindow().setAttributes(attributes);
    }

    public UserCreatingDialog(Context context) {
        this(context, false);
    }
}
