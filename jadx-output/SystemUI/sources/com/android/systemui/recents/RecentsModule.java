package com.android.systemui.recents;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.dagger.ContextComponentHelper;
import com.android.systemui.dagger.ContextComponentResolver;
import io.grpc.Status$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RecentsModule {
    public static RecentsImplementation provideRecentsImpl(Context context, ContextComponentHelper contextComponentHelper) {
        String string = context.getString(R.string.config_recentsComponent);
        if (string == null || string.length() == 0) {
            Status$$ExternalSyntheticBUOutline0.m("No recents component configured", null);
            return null;
        }
        RecentsImplementation recentsImplementation = (RecentsImplementation) ContextComponentResolver.resolve(string, ((ContextComponentResolver) contextComponentHelper).mRecentsCreators);
        if (recentsImplementation != null) {
            return recentsImplementation;
        }
        try {
            try {
                return (RecentsImplementation) context.getClassLoader().loadClass(string).newInstance();
            } catch (Throwable th) {
                Status$$ExternalSyntheticBUOutline0.m("Error creating recents component: ".concat(string), th);
                return null;
            }
        } catch (Throwable th2) {
            Status$$ExternalSyntheticBUOutline0.m("Error loading recents component: ".concat(string), th2);
            return null;
        }
    }
}
