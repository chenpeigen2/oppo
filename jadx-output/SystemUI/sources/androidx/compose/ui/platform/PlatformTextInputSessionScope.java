package androidx.compose.ui.platform;

import android.view.View;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PlatformTextInputSessionScope extends PlatformTextInputSession, CoroutineScope {
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // androidx.compose.ui.platform.PlatformTextInputSession
    /* synthetic */ View getView();

    @Override // androidx.compose.ui.platform.PlatformTextInputSession
    /* synthetic */ Object startInputMethod(PlatformTextInputMethodRequest platformTextInputMethodRequest, Continuation continuation);
}
