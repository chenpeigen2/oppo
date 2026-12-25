package com.android.systemui.keyguard.domain.interactor;

import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusKeyguardQuickAffordanceInteractorEx {
    public static final Companion Companion = new Companion();
    public static final String INTENT_USE_NATIVE_ANIM_LOGIC = "native_anim";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public Object clearselect(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    public Flow combinedConfigs(KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, List<? extends KeyguardQuickAffordanceConfig> list) {
        return null;
    }

    public ActivityTransitionAnimator.Controller createQuickAffordanceAnimController(View view) {
        return null;
    }

    public Object getAffordancePickerRepresentations(Continuation continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Map<String, List<String>> getCurrentSelections() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Object getPickerFlags(Continuation continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Object getSelections(Continuation continuation) {
        return MapsKt__MapsKt.emptyMap();
    }

    public Object getSlotPickerRepresentations(Continuation continuation) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Object oplusQuickAffordance(Flow flow, Continuation continuation) {
        return null;
    }

    public Object select(String str, String str2, Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    public Object unselect(String str, String str2, Continuation continuation) {
        return Boxing.boxBoolean(false);
    }
}
