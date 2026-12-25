package com.oplus.systemui.aod.lifecycle;

import android.content.res.Configuration;
import com.android.systemui.keyguard.Lifecycle;
import com.oplus.systemui.aod.controller.BaseAodController;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodLifecycle extends Lifecycle {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Observer {
        void onConfigurationChanged(Configuration configuration);

        void onDreamingCreated();

        void onDreamingDestroyed(boolean z);

        void onDreamingStarted(boolean z);

        void onDreamingStopped();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchAodStarShow$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements BiConsumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((BaseAodController) ((Observer) obj)).onAodStartShow(((Boolean) obj2).booleanValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchConfigurationChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final /* synthetic */ class C20121 implements BiConsumer {
        public static final C20121 INSTANCE = new C20121();

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((Observer) obj).onConfigurationChanged((Configuration) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.lifecycle.AodLifecycle$dispatchDreamStart$1, reason: invalid class name and case insensitive filesystem */
    public final /* synthetic */ class C20131 implements BiConsumer {
        public static final C20131 INSTANCE = new C20131();

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((Observer) obj).onDreamingStarted(((Boolean) obj2).booleanValue());
        }
    }

    public final void dispatchAodStarShow(Boolean bool) {
        dispatch(AnonymousClass1.INSTANCE, Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }

    public final void dispatchConfigurationChanged(Configuration configuration) {
        dispatch(C20121.INSTANCE, configuration);
    }

    public final void dispatchDreamStart(Boolean bool) {
        dispatch(C20131.INSTANCE, Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }
}
