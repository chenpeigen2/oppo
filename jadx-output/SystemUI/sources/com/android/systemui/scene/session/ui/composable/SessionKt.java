package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.android.systemui.scene.session.shared.SessionStorage;
import com.android.systemui.scene.session.ui.composable.SaveableSessionImpl;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SessionKt {
    public static final Session Session(SessionStorage sessionStorage) {
        return new SessionImpl(sessionStorage);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SessionDisposableEffect(com.android.systemui.scene.session.ui.composable.Session r9, java.lang.Object[] r10, java.lang.String r11, kotlin.jvm.functions.Function1 r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.session.ui.composable.SessionKt.SessionDisposableEffect(com.android.systemui.scene.session.ui.composable.Session, java.lang.Object[], java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final SaveableSession rememberSaveableSession(Object[] objArr, String str, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-241709661, i, -1, "com.android.systemui.scene.session.ui.composable.rememberSaveableSession (Session.kt:210)");
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.addSpread(objArr);
        spreadBuilder.add(SaveableSessionImpl.SessionSaver.INSTANCE);
        spreadBuilder.add(str);
        Object[] array = spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new SessionKt$$ExternalSyntheticLambda0(0);
            composer.updateRememberedValue(objRememberedValue);
        }
        SaveableSessionImpl saveableSessionImpl = (SaveableSessionImpl) RememberSaveableKt.rememberSaveable(array, (Function0) objRememberedValue, composer, 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return saveableSessionImpl;
    }

    public static final <T> T rememberSession(Session session, Object[] objArr, String str, Function0 function0, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        String str2 = str;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(503179745, i, -1, "com.android.systemui.scene.session.ui.composable.rememberSession (Session.kt:96)");
        }
        T t = (T) session.rememberSession(str2, Arrays.copyOf(objArr, objArr.length), function0, composer, ((i >> 6) & 14) | ((i >> 3) & 896) | ((i << 9) & 7168));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return t;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlinx.coroutines.CoroutineScope sessionCoroutineScope(com.android.systemui.scene.session.ui.composable.Session r16, java.lang.String r17, kotlin.jvm.functions.Function0 r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.session.ui.composable.SessionKt.sessionCoroutineScope(com.android.systemui.scene.session.ui.composable.Session, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):kotlinx.coroutines.CoroutineScope");
    }
}
