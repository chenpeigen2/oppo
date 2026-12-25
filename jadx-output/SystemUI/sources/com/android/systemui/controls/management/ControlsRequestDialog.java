package com.android.systemui.controls.management;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.service.controls.Control;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.ui.RenderInfo;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ControlsRequestDialog extends ComponentActivity implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ControlsRequestDialog";
    private final ControlsRequestDialog$callback$1 callback = new ControlsRequestDialog$callback$1();
    public Control control;
    public ComponentName controlComponent;
    private final ControlsController controller;
    private final ControlsListingController controlsListingController;
    private Dialog dialog;
    private final Executor mainExecutor;
    private final UserTracker userTracker;
    private final UserTracker.Callback userTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public ControlsRequestDialog(Executor executor, ControlsController controlsController, UserTracker userTracker, ControlsListingController controlsListingController) {
        this.mainExecutor = executor;
        this.controller = controlsController;
        this.userTracker = userTracker;
        this.controlsListingController = controlsListingController;
        ControlsRequestDialog$userTrackerCallback$1 controlsRequestDialog$userTrackerCallback$1 = new ControlsRequestDialog$userTrackerCallback$1();
        controlsRequestDialog$userTrackerCallback$1.this$0 = this;
        controlsRequestDialog$userTrackerCallback$1.startingUser = controlsController.getCurrentUserId();
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsRequestDialog$userTrackerCallback$1;
    }

    public final Dialog createDialog(CharSequence charSequence) throws Resources.NotFoundException {
        RenderInfo.Companion companion = RenderInfo.Companion;
        ComponentName componentName = this.controlComponent;
        if (componentName == null) {
            componentName = null;
        }
        Control control = this.control;
        if (control == null) {
            control = null;
        }
        RenderInfo renderInfoLookup = companion.lookup(this, componentName, control.getDeviceType(), 0);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.controls_dialog, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.requireViewById(R.id.icon);
        imageView.setImageDrawable(renderInfoLookup.getIcon());
        imageView.setImageTintList(imageView.getContext().getResources().getColorStateList(renderInfoLookup.getForeground(), imageView.getContext().getTheme()));
        TextView textView = (TextView) viewInflate.requireViewById(R.id.title);
        Control control2 = this.control;
        if (control2 == null) {
            control2 = null;
        }
        textView.setText(control2.getTitle());
        TextView textView2 = (TextView) viewInflate.requireViewById(R.id.subtitle);
        Control control3 = this.control;
        if (control3 == null) {
            control3 = null;
        }
        textView2.setText(control3.getSubtitle());
        viewInflate.requireViewById(R.id.control).setElevation(viewInflate.getResources().getFloat(R.dimen.control_card_elevation));
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle(getString(R.string.controls_dialog_title)).setMessage(getString(R.string.controls_dialog_message, new Object[]{charSequence})).setPositiveButton(R.string.controls_dialog_ok, this).setNegativeButton(android.R.string.cancel, this).setOnCancelListener(this).setView(viewInflate).create();
        SystemUIDialog.registerDismissListener(alertDialogCreate, null);
        alertDialogCreate.setCanceledOnTouchOutside(true);
        return alertDialogCreate;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        finish();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            ControlsController controlsController = this.controller;
            ComponentName componentName = this.controlComponent;
            if (componentName == null) {
                componentName = null;
            }
            Control control = this.control;
            if (control == null) {
                control = null;
            }
            CharSequence structure = control.getStructure();
            if (structure == null) {
                structure = "";
            }
            Control control2 = this.control;
            if (control2 == null) {
                control2 = null;
            }
            String controlId = control2.getControlId();
            Control control3 = this.control;
            if (control3 == null) {
                control3 = null;
            }
            CharSequence title = control3.getTitle();
            Control control4 = this.control;
            if (control4 == null) {
                control4 = null;
            }
            CharSequence subtitle = control4.getSubtitle();
            Control control5 = this.control;
            controlsController.addFavorite(componentName, structure, new ControlInfo(controlId, title, subtitle, (control5 != null ? control5 : null).getDeviceType()));
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.userTracker.addCallback(this.userTrackerCallback, this.mainExecutor);
        ((ControlsListingControllerImpl) this.controlsListingController).addCallback((Object) this.callback);
        int intExtra = getIntent().getIntExtra("android.intent.extra.USER_ID", -10000);
        int currentUserId = this.controller.getCurrentUserId();
        if (intExtra != currentUserId) {
            Log.w(TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("Current user (", currentUserId, intExtra, ") different from request user (", ")"));
            finish();
        }
        ComponentName componentName = (ComponentName) getIntent().getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        if (componentName == null) {
            Log.e(TAG, "Request did not contain componentName");
            finish();
            return;
        }
        this.controlComponent = componentName;
        Control control = (Control) getIntent().getParcelableExtra("android.service.controls.extra.CONTROL");
        if (control != null) {
            this.control = control;
        } else {
            Log.e(TAG, "Request did not contain control");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.userTracker.removeCallback(this.userTrackerCallback);
        ((ControlsListingControllerImpl) this.controlsListingController).removeCallback((Object) this.callback);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() throws Resources.NotFoundException {
        super.onResume();
        ControlsListingController controlsListingController = this.controlsListingController;
        ComponentName componentName = this.controlComponent;
        if (componentName == null) {
            componentName = null;
        }
        CharSequence appLabel = controlsListingController.getAppLabel(componentName);
        if (appLabel == null) {
            ComponentName componentName2 = this.controlComponent;
            Log.e(TAG, "The component specified (" + (componentName2 != null ? componentName2 : null).flattenToString() + " is not a valid ControlsProviderService");
            finish();
            return;
        }
        ControlsController controlsController = this.controller;
        ComponentName componentName3 = this.controlComponent;
        if (componentName3 == null) {
            componentName3 = null;
        }
        List<StructureInfo> favoritesForComponent = controlsController.getFavoritesForComponent(componentName3);
        if (!(favoritesForComponent instanceof Collection) || !favoritesForComponent.isEmpty()) {
            Iterator<T> it = favoritesForComponent.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                List<ControlInfo> controls = ((StructureInfo) it.next()).getControls();
                if (!(controls instanceof Collection) || !controls.isEmpty()) {
                    Iterator<T> it2 = controls.iterator();
                    while (it2.hasNext()) {
                        String controlId = ((ControlInfo) it2.next()).getControlId();
                        Control control = this.control;
                        if (control == null) {
                            control = null;
                        }
                        if (Intrinsics.areEqual(controlId, control.getControlId())) {
                            Control control2 = this.control;
                            Log.w(TAG, "The control " + ((Object) (control2 != null ? control2 : null).getTitle()) + " is already a favorite");
                            finish();
                        }
                    }
                }
            }
        }
        Dialog dialogCreateDialog = createDialog(appLabel);
        this.dialog = dialogCreateDialog;
        if (dialogCreateDialog != null) {
            dialogCreateDialog.show();
        }
    }
}
