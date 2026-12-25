package androidx.compose.ui.focus;

import androidx.compose.ui.geometry.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PlatformFocusOwner {
    Rect getEmbeddedViewFocusRect();

    /* renamed from: requestOwnerFocus-7o62pno, reason: not valid java name */
    boolean mo2801requestOwnerFocus7o62pno(FocusDirection focusDirection, Rect rect);
}
