package com.android.wm.shell.draganddrop;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipDescription;
import android.view.DragEvent;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import java.util.StringJoiner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DragUtils {
    private static final String TAG = "DragUtils";

    public static boolean canHandleDrag(DragEvent dragEvent) {
        return dragEvent.getClipData() != null && dragEvent.getClipData().getItemCount() > 0 && (isAppDrag(dragEvent.getClipDescription()) || getLaunchIntent(dragEvent) != null);
    }

    public static String dragFlagsToString(int i) {
        StringJoiner stringJoiner = new StringJoiner("|");
        if ((i & 256) != 0) {
            stringJoiner.add("GLOBAL");
        }
        if ((i & 1) != 0) {
            stringJoiner.add("GLOBAL_URI_READ");
        }
        if ((i & 2) != 0) {
            stringJoiner.add("GLOBAL_URI_WRITE");
        }
        if ((i & 64) != 0) {
            stringJoiner.add("GLOBAL_PERSISTABLE_URI_PERMISSION");
        }
        if ((i & 128) != 0) {
            stringJoiner.add("GLOBAL_PREFIX_URI_PERMISSION");
        }
        if ((i & 512) != 0) {
            stringJoiner.add("OPAQUE");
        }
        if ((i & 1024) != 0) {
            stringJoiner.add("ACCESSIBILITY_ACTION");
        }
        if ((i & 2048) != 0) {
            stringJoiner.add("REQUEST_SURFACE_FOR_RETURN_ANIMATION");
        }
        if ((i & 4096) != 0) {
            stringJoiner.add("GLOBAL_SAME_APPLICATION");
        }
        if ((i & 8192) != 0) {
            stringJoiner.add("START_INTENT_SENDER_ON_UNHANDLED_DRAG");
        }
        if ((i & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
            stringJoiner.add("HIDE_CALLING_TASK_ON_DRAG_START");
        }
        return stringJoiner.toString();
    }

    public static PendingIntent getLaunchIntent(ClipData clipData, int i) {
        if ((i & 8192) != 0 && clipData != null) {
            for (int i2 = 0; i2 < clipData.getItemCount(); i2++) {
                ClipData.Item itemAt = clipData.getItemAt(i2);
                if (itemAt.getIntentSender() != null) {
                    PendingIntent pendingIntent = new PendingIntent(itemAt.getIntentSender().getTarget());
                    if (pendingIntent.isActivity()) {
                        return pendingIntent;
                    }
                }
            }
        }
        return null;
    }

    public static String getMimeTypesConcatenated(ClipDescription clipDescription) {
        String string = "";
        if (clipDescription == null) {
            return "";
        }
        for (int i = 0; i < clipDescription.getMimeTypeCount(); i++) {
            if (i > 0) {
                string = string.concat(", ");
            }
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(string);
            sbM.append(clipDescription.getMimeType(i));
            string = sbM.toString();
        }
        return string;
    }

    public static boolean isAppDrag(ClipDescription clipDescription) {
        return clipDescription.hasMimeType("application/vnd.android.activity") || clipDescription.hasMimeType("application/vnd.android.shortcut") || clipDescription.hasMimeType("application/vnd.android.task");
    }

    public static PendingIntent getLaunchIntent(DragEvent dragEvent) {
        return getLaunchIntent(dragEvent.getClipData(), dragEvent.getDragFlags());
    }
}
