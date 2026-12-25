package com.android.systemui.plugins.template;

import android.animation.Animator;
import android.os.Bundle;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ITemplateViewWrapper {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String KEY_ANIM_TYPE = "animType";
    public static final String KEY_CARD_SIZE = "cardSize";
    public static final String KEY_FROM_STATE = "fromState";
    public static final String KEY_TO_STATE = "toState";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String KEY_ANIM_TYPE = "animType";
        public static final String KEY_CARD_SIZE = "cardSize";
        public static final String KEY_FROM_STATE = "fromState";
        public static final String KEY_TO_STATE = "toState";

        private Companion() {
        }
    }

    Animator createAnimator(Bundle bundle);

    View getView(int i);

    void updateData(Bundle bundle);

    void updateUiConfig(Bundle bundle);
}
