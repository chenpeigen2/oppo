package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import com.android.systemui.controls.ui.ControlsActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsEditingActivity$bindButtons$2$1 implements View.OnClickListener {
    public /* synthetic */ ControlsEditingActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ControlsEditingActivity.access$saveFavorites(this.this$0);
        this.this$0.startActivity(new Intent(this.this$0.getApplicationContext(), (Class<?>) ControlsActivity.class), ActivityOptions.makeSceneTransitionAnimation(this.this$0, new Pair[0]).toBundle());
        this.this$0.animateExitAndFinish();
    }
}
