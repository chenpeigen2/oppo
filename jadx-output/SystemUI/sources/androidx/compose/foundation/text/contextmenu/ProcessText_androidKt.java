package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope_androidKt;
import androidx.compose.foundation.text.contextmenu.data.ProcessTextKey;
import androidx.compose.ui.text.TextRange;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ProcessText_androidKt {
    /* renamed from: addProcessedTextContextMenuItems-UAq72N0, reason: not valid java name */
    public static final void m790addProcessedTextContextMenuItemsUAq72N0(TextContextMenuBuilderScope textContextMenuBuilderScope, Context context, boolean z, CharSequence charSequence, long j) {
        if (TextRange.m4215getCollapsedimpl(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryProcessTextActivities = ProcessTextApi23Impl.INSTANCE.queryProcessTextActivities(context);
        if (listQueryProcessTextActivities.isEmpty()) {
            return;
        }
        textContextMenuBuilderScope.separator();
        int size = listQueryProcessTextActivities.size();
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = listQueryProcessTextActivities.get(i);
            ProcessTextKey processTextKey = new ProcessTextKey();
            processTextKey.id = i;
            VarHandle.storeStoreFence();
            String string = resolveInfo.loadLabel(packageManager).toString();
            ProcessText_androidKt$$ExternalSyntheticLambda0 processText_androidKt$$ExternalSyntheticLambda0 = new ProcessText_androidKt$$ExternalSyntheticLambda0();
            processText_androidKt$$ExternalSyntheticLambda0.f$0 = context;
            processText_androidKt$$ExternalSyntheticLambda0.f$1 = resolveInfo;
            processText_androidKt$$ExternalSyntheticLambda0.f$2 = z;
            processText_androidKt$$ExternalSyntheticLambda0.f$3 = charSequence;
            processText_androidKt$$ExternalSyntheticLambda0.f$4 = j;
            VarHandle.storeStoreFence();
            TextContextMenuBuilderScope_androidKt.item(textContextMenuBuilderScope, processTextKey, string, 0, processText_androidKt$$ExternalSyntheticLambda0);
        }
        textContextMenuBuilderScope.separator();
    }
}
