package com.android.systemui.media.controls.shared;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.PlaybackState;
import android.os.BadParcelableException;
import android.util.Log;
import com.android.systemui.biometrics.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class MediaProcessingHelperKt {
    private static final String TAG = "MediaProcessingHelper";

    public static final boolean areCustomActionListsEqual(List<PlaybackState.CustomAction> list, List<PlaybackState.CustomAction> list2) {
        if (list != list2) {
            if (list != null && list2 != null && list.size() == list2.size()) {
                for (Pair pair : SequencesKt___SequencesKt.zip(CollectionsKt___CollectionsKt.asSequence(list), CollectionsKt___CollectionsKt.asSequence(list2))) {
                    PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) pair.component1();
                    PlaybackState.CustomAction customAction2 = (PlaybackState.CustomAction) pair.component2();
                    if (Intrinsics.areEqual(customAction.getAction(), customAction2.getAction()) && Intrinsics.areEqual(customAction.getName(), customAction2.getName()) && customAction.getIcon() == customAction2.getIcon()) {
                        if ((customAction.getExtras() == null) == (customAction2.getExtras() == null)) {
                            if (customAction.getExtras() != null) {
                                for (String str : customAction.getExtras().keySet()) {
                                    try {
                                        if (!Intrinsics.areEqual(customAction.getExtras().get(str), customAction2.getExtras().get(str))) {
                                        }
                                    } catch (BadParcelableException e) {
                                        Log.e(TAG, "Cannot unparcel extras", e);
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean areIconsEqual(Context context, Icon icon, Icon icon2) {
        Bitmap bitmap;
        if (Intrinsics.areEqual(icon, icon2)) {
            return true;
        }
        if (icon != null && icon2 != null && icon.getType() == icon2.getType()) {
            if (icon.getType() != 1 && icon.getType() != 5) {
                if (icon.getType() == 3 || icon.getType() == 2) {
                    return icon.sameAs(icon2);
                }
                Drawable drawableLoadDrawable = icon.loadDrawable(context);
                Drawable drawableLoadDrawable2 = icon2.loadDrawable(context);
                if (drawableLoadDrawable == null || (bitmap = Utils.toBitmap(drawableLoadDrawable)) == null) {
                    return false;
                }
                return bitmap.sameAs(drawableLoadDrawable2 != null ? Utils.toBitmap(drawableLoadDrawable2) : null);
            }
            if (!icon.getBitmap().isRecycled() && !icon2.getBitmap().isRecycled()) {
                return icon.sameAs(icon2) || icon.getBitmap().sameAs(icon2.getBitmap());
            }
            Log.e(TAG, "Cannot compare recycled bitmap");
        }
        return false;
    }

    public static final long getActiveTimestamp(SystemClock systemClock) {
        ((SystemClockImpl) systemClock).getClass();
        return android.os.SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a0 A[EDGE_INSN: B:138:0x02a0->B:123:0x02a0 BREAK  A[LOOP:1: B:87:0x01f5->B:142:?], EDGE_INSN: B:139:0x02a0->B:123:0x02a0 BREAK  A[LOOP:1: B:87:0x01f5->B:142:?], EDGE_INSN: B:140:0x02a0->B:123:0x02a0 BREAK  A[LOOP:1: B:87:0x01f5->B:142:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isSameMediaData(android.content.Context r8, android.media.session.MediaController r9, com.android.systemui.media.controls.shared.model.MediaData r10, com.android.systemui.media.controls.shared.model.MediaData r11) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.shared.MediaProcessingHelperKt.isSameMediaData(android.content.Context, android.media.session.MediaController, com.android.systemui.media.controls.shared.model.MediaData, com.android.systemui.media.controls.shared.model.MediaData):boolean");
    }
}
