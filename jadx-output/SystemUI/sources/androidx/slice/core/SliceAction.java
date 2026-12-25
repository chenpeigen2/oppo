package androidx.slice.core;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SliceAction {
    PendingIntent getAction();

    CharSequence getContentDescription();

    IconCompat getIcon();

    int getImageMode();

    String getKey();

    int getPriority();

    CharSequence getTitle();

    boolean isToggle();

    SliceAction setChecked(boolean z);

    SliceAction setContentDescription(CharSequence charSequence);

    SliceAction setKey(String str);

    SliceAction setPriority(int i);
}
