package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionAdjustment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TextDragObserver {
    void onCancel();

    /* renamed from: onDown-k-4lQ0M, reason: not valid java name */
    void mo761onDownk4lQ0M();

    /* renamed from: onDrag-k-4lQ0M, reason: not valid java name */
    void mo762onDragk4lQ0M(long j);

    /* renamed from: onStart-3MmeM6k, reason: not valid java name */
    void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment);

    void onStop();

    void onUp();
}
