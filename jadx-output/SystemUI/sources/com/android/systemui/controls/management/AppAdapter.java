package com.android.systemui.controls.management;

import android.R;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.ControlsServiceInfo;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppAdapter extends RecyclerView.Adapter {
    private final Set<String> authorizedPanels;
    private final AppAdapter$callback$1 callback;
    private final FavoritesRenderer favoritesRenderer;
    private final LayoutInflater layoutInflater;
    private List<? extends ControlsServiceInfo> listOfServices = CollectionsKt__CollectionsKt.emptyList();
    private final Function1 onAppSelected;
    private final Resources resources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Holder extends RecyclerView.ViewHolder {
        private final FavoritesRenderer favRenderer;
        private final TextView favorites;
        private final ImageView icon;
        private final TextView title;
        private final View view;

        public Holder(View view, FavoritesRenderer favoritesRenderer) {
            super(view);
            this.favRenderer = favoritesRenderer;
            View view2 = this.itemView;
            this.view = view2;
            this.icon = (ImageView) view2.requireViewById(R.id.icon);
            this.title = (TextView) this.itemView.requireViewById(R.id.title);
            this.favorites = (TextView) this.itemView.requireViewById(com.android.systemui.R.id.favorites);
        }

        public final void bindData(ControlsServiceInfo controlsServiceInfo) {
            this.icon.setImageDrawable(controlsServiceInfo.loadIcon());
            this.title.setText(controlsServiceInfo.loadLabel());
            String strRenderFavoritesForComponent = controlsServiceInfo.getPanelActivity() == null ? this.favRenderer.renderFavoritesForComponent(controlsServiceInfo.componentName) : null;
            this.favorites.setText(strRenderFavoritesForComponent);
            this.favorites.setVisibility(strRenderFavoritesForComponent == null ? 8 : 0);
        }

        public final FavoritesRenderer getFavRenderer() {
            return this.favRenderer;
        }

        public final View getView() {
            return this.view;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.AppAdapter$onBindViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ int $index;
        public /* synthetic */ AppAdapter this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.onAppSelected.invoke(this.this$0.listOfServices.get(this.$index));
        }
    }

    public AppAdapter(Executor executor, Executor executor2, Lifecycle lifecycle, ControlsListingController controlsListingController, LayoutInflater layoutInflater, Function1 function1, FavoritesRenderer favoritesRenderer, Resources resources, Set<String> set) {
        this.layoutInflater = layoutInflater;
        this.onAppSelected = function1;
        this.favoritesRenderer = favoritesRenderer;
        this.resources = resources;
        this.authorizedPanels = set;
        AppAdapter$callback$1 appAdapter$callback$1 = new AppAdapter$callback$1();
        appAdapter$callback$1.$backgroundExecutor = executor;
        appAdapter$callback$1.this$0 = this;
        appAdapter$callback$1.$uiExecutor = executor2;
        VarHandle.storeStoreFence();
        this.callback = appAdapter$callback$1;
        controlsListingController.observe(lifecycle, appAdapter$callback$1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listOfServices.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(Holder holder, int i) {
        holder.bindData(this.listOfServices.get(i));
        View view = holder.getView();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$index = i;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public Holder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new Holder(this.layoutInflater.inflate(com.android.systemui.R.layout.controls_app_item, viewGroup, false), this.favoritesRenderer);
    }
}
