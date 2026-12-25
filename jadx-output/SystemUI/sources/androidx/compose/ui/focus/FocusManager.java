package androidx.compose.ui.focus;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FocusManager {
    static void clearFocus$default(FocusManager focusManager) {
        FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) focusManager;
        focusOwnerImpl.getClass();
        focusOwnerImpl.m2775clearFocusI7lrPNg(FocusDirection.Companion.m2761getExitdhqQ8s(), false, true);
    }
}
