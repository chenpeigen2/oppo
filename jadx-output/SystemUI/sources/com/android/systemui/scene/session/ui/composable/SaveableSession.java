package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.saveable.Saver;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SaveableSession extends Session {
    <T> T rememberSaveableSession(Object[] objArr, Saver saver, String str, Function0 function0, Composer composer, int i);

    @Override // com.android.systemui.scene.session.ui.composable.Session
    /* synthetic */ Object rememberSession(String str, Object[] objArr, Function0 function0, Composer composer, int i);
}
