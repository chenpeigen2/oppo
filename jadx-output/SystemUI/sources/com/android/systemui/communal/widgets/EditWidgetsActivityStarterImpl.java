package com.android.systemui.communal.widgets;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.R;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EditWidgetsActivityStarterImpl implements EditWidgetsActivityStarter {
    private final ActivityStarter activityStarter;
    private final Context applicationContext;
    private final CommunalSceneInteractor communalSceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.EditWidgetsActivityStarterImpl$startActivity$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements ActivityStarter.Callback {
        public /* synthetic */ EditWidgetsActivityStarterImpl this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.Callback
        public final void onActivityStarted(int i) {
            if (i == -96) {
                this.this$0.communalSceneInteractor.setEditModeState(null);
            }
        }
    }

    public EditWidgetsActivityStarterImpl(Context context, ActivityStarter activityStarter, CommunalSceneInteractor communalSceneInteractor) {
        this.applicationContext = context;
        this.activityStarter = activityStarter;
        this.communalSceneInteractor = communalSceneInteractor;
    }

    public final void startActivity(boolean z) {
        if (this.communalSceneInteractor.getEditModeState().getValue() != null) {
            return;
        }
        this.communalSceneInteractor.setEditModeState(EditModeState.STARTING);
        ActivityOptions activityOptionsMakeCustomTaskAnimation = ActivityOptions.makeCustomTaskAnimation(this.applicationContext, R.anim.hub_edit_mode_activity_enter, R.anim.hub_edit_mode_activity_exit, null, null, null);
        activityOptionsMakeCustomTaskAnimation.setOverrideTaskTransition(true);
        ActivityStarter activityStarter = this.activityStarter;
        Intent intentAddFlags = new Intent(this.applicationContext, (Class<?>) EditWidgetsActivity.class).addFlags(268468224);
        intentAddFlags.putExtra(EditWidgetsActivity.EXTRA_OPEN_WIDGET_PICKER_ON_START, z);
        String string = this.applicationContext.getResources().getString(R.string.unlock_reason_to_customize_widgets);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.startActivityDismissingKeyguard(intentAddFlags, true, true, string, activityOptionsMakeCustomTaskAnimation, anonymousClass2);
    }
}
