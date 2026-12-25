package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import androidx.compose.ui.text.TextRange;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProcessTextApi23Impl$$ExternalSyntheticLambda1 implements Function5 {
    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        TextRange textRange = (TextRange) obj5;
        String string = ((CharSequence) obj4).subSequence(TextRange.m4218getMinimpl(textRange.packedValue), TextRange.m4217getMaximpl(textRange.packedValue)).toString();
        Intent intentCreateProcessTextIntentForResolveInfo = ProcessTextApi23Impl.INSTANCE.createProcessTextIntentForResolveInfo((ResolveInfo) obj2, zBooleanValue);
        intentCreateProcessTextIntentForResolveInfo.putExtra("android.intent.extra.PROCESS_TEXT", string);
        ((Context) obj).startActivity(intentCreateProcessTextIntentForResolveInfo);
        return Unit.INSTANCE;
    }
}
