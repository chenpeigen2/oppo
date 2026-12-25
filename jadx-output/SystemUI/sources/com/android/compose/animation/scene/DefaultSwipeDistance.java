package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.IntSize;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultSwipeDistance implements UserActionDistance {
    public static final DefaultSwipeDistance INSTANCE = new DefaultSwipeDistance();

    @Override // com.android.compose.animation.scene.UserActionDistance
    public float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
        long j;
        IntSize intSizeMo4861targetSizeGG5KONw = userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey);
        if (intSizeMo4861targetSizeGG5KONw != null) {
            long j2 = intSizeMo4861targetSizeGG5KONw.packedValue;
            int iOrdinal = orientation.ordinal();
            if (iOrdinal == 0) {
                j = j2 & 4294967295L;
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return 0.0f;
                }
                j = j2 >> 32;
            }
            return (int) j;
        }
        StringBuilder sb = new StringBuilder("fromContent does not have a targetSize\n");
        sb.append("  fromContent: " + contentKey);
        sb.append('\n');
        sb.append("  toContent: " + contentKey2);
        sb.append('\n');
        sb.append("  toContentSize: " + userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey2));
        sb.append('\n');
        throw new IllegalStateException(sb.toString().toString());
    }
}
