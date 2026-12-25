package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsFavoritingActivity$bindButtons$1$1 implements View.OnClickListener {
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ ControlsFavoritingActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.this$0.component == null) {
            return;
        }
        ControlsFavoritingActivity.access$saveFavorites(this.this$0);
        ControlsFavoritingActivity controlsFavoritingActivity = this.this$0;
        Intent intent = new Intent(this.$this_apply.getContext(), (Class<?>) ControlsEditingActivity.class);
        ControlsFavoritingActivity controlsFavoritingActivity2 = this.this$0;
        intent.putExtra("android.intent.extra.COMPONENT_NAME", controlsFavoritingActivity2.component);
        intent.putExtra("extra_app_label", controlsFavoritingActivity2.appName);
        intent.putExtra(ControlsEditingActivity.EXTRA_FROM_FAVORITING, true);
        List list = controlsFavoritingActivity2.listOfStructures;
        ViewPager2 viewPager2 = controlsFavoritingActivity2.structurePager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        intent.putExtra("extra_structure", ((StructureContainer) list.get(viewPager2.getCurrentItem())).getStructureName());
        controlsFavoritingActivity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this.this$0, new Pair[0]).toBundle());
    }
}
