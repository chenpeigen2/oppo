package com.android.systemui.controls.management;

import android.content.ComponentName;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.controls.ControlInterface;
import com.android.systemui.controls.CustomIconCache;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.management.ControlsEditingActivity;
import com.android.systemui.controls.management.ControlsModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FavoritesModel implements ControlsModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FavoritesModel";
    private RecyclerView.Adapter adapter;
    private final ComponentName componentName;
    private final CustomIconCache customIconCache;
    public int dividerPosition;
    private final List<ElementWrapper> elements;
    private final FavoritesModelCallback favoritesModelCallback;
    private final ItemTouchHelper.SimpleCallback itemTouchHelperCallback;
    public boolean modified;
    private final ControlsModel.MoveHelper moveHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FavoritesModelCallback extends ControlsModel.ControlsModelCallback {
    }

    public FavoritesModel(CustomIconCache customIconCache, ComponentName componentName, List<ControlInfo> list, FavoritesModelCallback favoritesModelCallback) {
        this.customIconCache = customIconCache;
        this.componentName = componentName;
        this.favoritesModelCallback = favoritesModelCallback;
        FavoritesModel$moveHelper$1 favoritesModel$moveHelper$1 = new FavoritesModel$moveHelper$1();
        favoritesModel$moveHelper$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.moveHelper = favoritesModel$moveHelper$1;
        List<ControlInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ControlInfoWrapper(this.componentName, (ControlInfo) it.next(), true, new FavoritesModel$elements$1$1(2, this.customIconCache, CustomIconCache.class, "retrieve", "retrieve(Landroid/content/ComponentName;Ljava/lang/String;)Landroid/graphics/drawable/Icon;", 0)));
        }
        this.elements = CollectionsKt___CollectionsKt.plus((Collection<? extends DividerWrapper>) arrayList, new DividerWrapper(false, false));
        this.dividerPosition = getElements().size() - 1;
        this.itemTouchHelperCallback = new ItemTouchHelper.SimpleCallback() { // from class: com.android.systemui.controls.management.FavoritesModel$itemTouchHelperCallback$1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean canDropOver(RecyclerView.ViewHolder viewHolder) {
                return viewHolder.getBindingAdapterPosition() < this.this$0.dividerPosition;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                return viewHolder.getBindingAdapterPosition() < this.this$0.dividerPosition ? 983055 : 0;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
                this.this$0.onMoveItemInternal(viewHolder.getBindingAdapterPosition(), viewHolder2.getBindingAdapterPosition());
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
            }
        };
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public void attachAdapter(RecyclerView.Adapter adapter) {
        this.adapter = adapter;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public void changeFavoriteStatus(String str, boolean z) {
        Iterator<ElementWrapper> it = getElements().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            Object obj = (ElementWrapper) it.next();
            if ((obj instanceof ControlInterface) && Intrinsics.areEqual(((ControlInterface) obj).getControlId(), str)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = this.dividerPosition;
        if (i >= i2 || !z) {
            if (i <= i2 || z) {
                if (z) {
                    onMoveItemInternal(i, i2);
                } else {
                    onMoveItemInternal(i, getElements().size() - 1);
                }
            }
        }
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public List<ElementWrapper> getElements() {
        return this.elements;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public List<ControlInfo> getFavorites() {
        List listTake = CollectionsKt___CollectionsKt.take(getElements(), this.dividerPosition);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList.add(((ControlInfoWrapper) ((ElementWrapper) it.next())).getControlInfo());
        }
        return arrayList;
    }

    public final ItemTouchHelper.SimpleCallback getItemTouchHelperCallback() {
        return this.itemTouchHelperCallback;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public ControlsModel.MoveHelper getMoveHelper() {
        return this.moveHelper;
    }

    public final void onMoveItemInternal(int i, int i2) {
        RecyclerView.Adapter adapter;
        boolean z;
        RecyclerView.Adapter adapter2;
        int i3 = this.dividerPosition;
        if (i == i3) {
            return;
        }
        boolean z2 = false;
        if ((i < i3 && i2 >= i3) || (i > i3 && i2 <= i3)) {
            if (i < i3 && i2 >= i3) {
                ((ControlInfoWrapper) getElements().get(i)).setFavorite(false);
            } else if (i > i3 && i2 <= i3) {
                ((ControlInfoWrapper) getElements().get(i)).setFavorite(true);
            }
            int i4 = this.dividerPosition;
            if (i >= i4 || i2 < i4) {
                if (i > i4 && i2 <= i4) {
                    int i5 = i4 + 1;
                    this.dividerPosition = i5;
                    if (i5 == 1) {
                        updateDividerNone(i4, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.dividerPosition == getElements().size() - 1) {
                        ((DividerWrapper) getElements().get(i4)).setShowDivider(false);
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                }
                if (z2 && (adapter2 = this.adapter) != null) {
                    adapter2.notifyItemChanged(i4);
                }
                z2 = true;
            } else {
                int i6 = i4 - 1;
                this.dividerPosition = i6;
                if (i6 == 0) {
                    updateDividerNone(i4, true);
                    z2 = true;
                }
                if (this.dividerPosition == getElements().size() - 2) {
                    ((DividerWrapper) getElements().get(i4)).setShowDivider(true);
                    z2 = true;
                }
                if (z2) {
                    adapter2.notifyItemChanged(i4);
                }
                z2 = true;
            }
        }
        if (i < i2) {
            int i7 = i;
            while (i7 < i2) {
                int i8 = i7 + 1;
                Collections.swap(getElements(), i7, i8);
                i7 = i8;
            }
        } else {
            int i9 = i2 + 1;
            if (i9 <= i) {
                int i10 = i;
                while (true) {
                    Collections.swap(getElements(), i10, i10 - 1);
                    if (i10 == i9) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
        }
        RecyclerView.Adapter adapter3 = this.adapter;
        if (adapter3 != null) {
            adapter3.notifyItemMoved(i, i2);
        }
        if (z2 && (adapter = this.adapter) != null) {
            adapter.notifyItemChanged(i2, new Object());
        }
        if (this.modified) {
            return;
        }
        this.modified = true;
        ((ControlsEditingActivity$favoritesModelCallback$1) this.favoritesModelCallback).onFirstChange();
    }

    public final void updateDividerNone(int i, boolean z) {
        ((DividerWrapper) getElements().get(i)).setShowNone(z);
        TextView textView = ((ControlsEditingActivity$favoritesModelCallback$1) this.favoritesModelCallback).this$0.subtitle;
        if (z) {
            if (textView == null) {
                textView = null;
            }
            ControlsEditingActivity.Companion companion = ControlsEditingActivity.Companion;
            textView.setText(R.string.controls_favorite_removed);
            return;
        }
        if (textView == null) {
            textView = null;
        }
        ControlsEditingActivity.Companion companion2 = ControlsEditingActivity.Companion;
        textView.setText(R.string.controls_favorite_rearrange);
    }
}
