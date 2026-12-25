package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextToolbarHelperApi28 {
    public static final TextToolbarHelperApi28 INSTANCE = new TextToolbarHelperApi28();

    public final void addLegacyMenuItem(Menu menu, int i, Context context, TextClassification textClassification) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, R.id.textAssist, i, textClassification.getLabel());
        menuItemAdd.setShowAsAction(2);
        menuItemAdd.setIcon(textClassification.getIcon());
        TextToolbarHelperApi28$$ExternalSyntheticLambda0 textToolbarHelperApi28$$ExternalSyntheticLambda0 = new TextToolbarHelperApi28$$ExternalSyntheticLambda0();
        textToolbarHelperApi28$$ExternalSyntheticLambda0.f$0 = context;
        textToolbarHelperApi28$$ExternalSyntheticLambda0.f$1 = textClassification;
        VarHandle.storeStoreFence();
        menuItemAdd.setOnMenuItemClickListener(textToolbarHelperApi28$$ExternalSyntheticLambda0);
    }

    public final void addMenuItem(Menu menu, int i, Context context, boolean z, RemoteAction remoteAction) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, z ? 16908353 : 0, i, remoteAction.getTitle());
        menuItemAdd.setShowAsAction(z ? 2 : 0);
        if (z || remoteAction.shouldShowIcon()) {
            menuItemAdd.setIcon(remoteAction.getIcon().loadDrawable(context));
        }
        TextToolbarHelperApi28$$ExternalSyntheticLambda1 textToolbarHelperApi28$$ExternalSyntheticLambda1 = new TextToolbarHelperApi28$$ExternalSyntheticLambda1();
        textToolbarHelperApi28$$ExternalSyntheticLambda1.f$0 = remoteAction;
        VarHandle.storeStoreFence();
        menuItemAdd.setOnMenuItemClickListener(textToolbarHelperApi28$$ExternalSyntheticLambda1);
    }

    public final void addMenuItem(Menu menu, int i, Context context, TextClassification textClassification, int i2) {
        if (i2 < 0) {
            addLegacyMenuItem(menu, i, context, textClassification);
        } else {
            addMenuItem(menu, i, context, i2 == 0, textClassification.getActions().get(i2));
        }
    }
}
