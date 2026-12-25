package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.Saver;
import com.android.systemui.scene.session.shared.SessionStorage;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.scene.session.ui.composable.Session;
import com.android.systemui.scene.session.ui.composable.SessionKt;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationsShadeSessionModule {
    public static final NotificationsShadeSessionModule INSTANCE = new NotificationsShadeSessionModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.NotificationsShadeSessionModule$provideShadeSession$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements SaveableSession, Session {
        public /* synthetic */ Session $$delegate_0;

        @Override // com.android.systemui.scene.session.ui.composable.SaveableSession
        public final Object rememberSaveableSession(Object[] objArr, Saver saver, String str, Function0 function0, Composer composer, int i) {
            composer.startReplaceGroup(-244944748);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-244944748, i, -1, "com.android.systemui.notifications.ui.composable.NotificationsShadeSessionModule.provideShadeSession.<no name provided>.rememberSaveableSession (NotificationsShadeSessionModule.kt:40)");
            }
            int i2 = i >> 3;
            Object objRememberSession = rememberSession(str, Arrays.copyOf(objArr, objArr.length), function0, composer, ((i >> 6) & 14) | (i2 & 896) | (i2 & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return objRememberSession;
        }

        @Override // com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.scene.session.ui.composable.Session
        public final Object rememberSession(String str, Object[] objArr, Function0 function0, Composer composer, int i) {
            composer.startReplaceGroup(404578024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(404578024, i, -1, "com.android.systemui.notifications.ui.composable.NotificationsShadeSessionModule.provideShadeSession.<no name provided>.rememberSession (NotificationsShadeSessionModule.kt:0)");
            }
            Object objRememberSession = this.$$delegate_0.rememberSession(str, objArr, function0, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return objRememberSession;
        }
    }

    public final SaveableSession provideShadeSession(SessionStorage sessionStorage) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$$delegate_0 = SessionKt.Session(sessionStorage);
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final SessionStorage provideShadeSessionStorage() {
        return new SessionStorage();
    }
}
