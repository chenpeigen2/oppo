package com.android.systemui.personalcontext.attribution;

import android.content.DialogInterface;
import android.os.Bundle;
import android.service.personalcontext.insight.interaction.AttributionDetails;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AttributionActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_KEY_ATTRIBUTION_DETAILS = "EXTRA_KEY_ATTRIBUTION_DETAILS";
    public static final String TAG = "AttributionActivity";
    private AlertDialog dialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AttributionDetails attributionDetails = (AttributionDetails) getIntent().getParcelableExtra(EXTRA_KEY_ATTRIBUTION_DETAILS, AttributionDetails.class);
        if (attributionDetails == null) {
            Log.e(TAG, "AttributionDetails not specified. Finishing activity");
            finish();
        }
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        AttributionActivity$$ExternalSyntheticLambda0 attributionActivity$$ExternalSyntheticLambda0 = new AttributionActivity$$ExternalSyntheticLambda0();
        attributionActivity$$ExternalSyntheticLambda0.f$0 = attributionDetails;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-857040206, true, attributionActivity$$ExternalSyntheticLambda0));
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this, R.style.Theme_AttributionDialog);
        materialAlertDialogBuilder.setView((View) composeView);
        AttributionActivity$showDialog$1$1 attributionActivity$showDialog$1$1 = new AttributionActivity$showDialog$1$1();
        attributionActivity$showDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        materialAlertDialogBuilder.setOnDismissListener((DialogInterface.OnDismissListener) attributionActivity$showDialog$1$1);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        alertDialogCreate.show();
        this.dialog = alertDialogCreate;
    }
}
