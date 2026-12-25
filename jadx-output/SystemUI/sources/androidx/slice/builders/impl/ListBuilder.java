package androidx.slice.builders.impl;

import android.app.PendingIntent;
import android.os.PersistableBundle;
import androidx.slice.builders.ListBuilder;
import java.time.Duration;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ListBuilder {
    void addRow(ListBuilder.RowBuilder rowBuilder);

    void setColor(int i);

    void setHeader(ListBuilder.HeaderBuilder headerBuilder);

    void setHostExtras(PersistableBundle persistableBundle);

    void setIsError(boolean z);

    void setKeywords(Set<String> set);

    void setLayoutDirection(int i);

    void setSeeMoreAction(PendingIntent pendingIntent);

    void setSeeMoreRow(ListBuilder.RowBuilder rowBuilder);

    void setTtl(long j);

    void setTtl(Duration duration);
}
