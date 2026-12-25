package com.android.systemui.statusbar.layout;

import android.content.Context;
import android.graphics.Rect;
import android.view.InsetsFlags;
import android.view.ViewDebug;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.util.ContrastColorUtil;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LetterboxAppearanceCalculator implements Dumpable {
    public final int darkAppearanceIconColor;
    private Integer lastAppearance;
    private List<? extends AppearanceRegion> lastAppearanceRegions;
    private LetterboxAppearance lastLetterboxAppearance;
    private List<? extends LetterboxDetails> lastLetterboxes;
    private final LetterboxBackgroundProvider letterboxBackgroundProvider;
    public final int lightAppearanceIconColor;

    public LetterboxAppearanceCalculator(Context context, DumpManager dumpManager, LetterboxBackgroundProvider letterboxBackgroundProvider) {
        this.letterboxBackgroundProvider = letterboxBackgroundProvider;
        this.darkAppearanceIconColor = context.getColor(R.color.light_mode_icon_color_single_tone);
        this.lightAppearanceIconColor = context.getColor(R.color.dark_mode_icon_color_single_tone);
        dumpManager.registerCriticalDumpable(this);
    }

    private final int getOuterAppearance() {
        int letterboxBackgroundColor = this.letterboxBackgroundProvider.getLetterboxBackgroundColor();
        return ContrastColorUtil.calculateContrast(this.lightAppearanceIconColor, letterboxBackgroundColor) > ContrastColorUtil.calculateContrast(this.darkAppearanceIconColor, letterboxBackgroundColor) ? 8 : 0;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        Integer num = this.lastAppearance;
        String strFlagsToString = num != null ? ViewDebug.flagsToString(InsetsFlags.class, "appearance", num.intValue()) : null;
        printWriter.println(StringsKt__IndentKt.trimIndent("\n           lastAppearance: " + strFlagsToString + "\n           lastAppearanceRegion: " + this.lastAppearanceRegions + ",\n           lastLetterboxes: " + this.lastLetterboxes + ",\n           lastLetterboxAppearance: " + this.lastLetterboxAppearance + "\n       "));
    }

    public final LetterboxAppearance getLetterboxAppearance(int i, List<? extends AppearanceRegion> list, List<? extends LetterboxDetails> list2, BoundsPair boundsPair) {
        LetterboxAppearance letterboxAppearance;
        Object next;
        this.lastAppearance = Integer.valueOf(i);
        this.lastAppearanceRegions = list;
        this.lastLetterboxes = list2;
        if (this.letterboxBackgroundProvider.isLetterboxBackgroundMultiColored) {
            letterboxAppearance = new LetterboxAppearance(i | 32, list);
            break;
        }
        List<? extends LetterboxDetails> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (LetterboxDetails letterboxDetails : list3) {
                Rect letterboxInnerBounds = letterboxDetails.getLetterboxInnerBounds();
                Rect start = boundsPair.getStart();
                if (!((letterboxInnerBounds.contains(start) || start.contains(letterboxInnerBounds)) ? false : letterboxInnerBounds.intersects(start.left, start.top, start.right, start.bottom))) {
                    Rect letterboxInnerBounds2 = letterboxDetails.getLetterboxInnerBounds();
                    Rect end = boundsPair.getEnd();
                    if ((letterboxInnerBounds2.contains(end) || end.contains(letterboxInnerBounds2)) ? false : letterboxInnerBounds2.intersects(end.left, end.top, end.right, end.bottom)) {
                    }
                }
                letterboxAppearance = new LetterboxAppearance(i | 32, list);
            }
        }
        int i2 = i & (-33);
        List<? extends AppearanceRegion> list4 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (AppearanceRegion appearanceRegion : list4) {
            Iterator<T> it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((LetterboxDetails) next).getLetterboxFullBounds(), appearanceRegion.getBounds())) {
                    break;
                }
            }
            LetterboxDetails letterboxDetails2 = (LetterboxDetails) next;
            if (letterboxDetails2 != null) {
                appearanceRegion = new AppearanceRegion(appearanceRegion.getAppearance(), letterboxDetails2.getLetterboxInnerBounds());
            }
            arrayList.add(appearanceRegion);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (LetterboxDetails letterboxDetails3 : list3) {
            int outerAppearance = getOuterAppearance();
            Rect letterboxInnerBounds3 = letterboxDetails3.getLetterboxInnerBounds();
            Rect letterboxFullBounds = letterboxDetails3.getLetterboxFullBounds();
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Rect[]{new Rect(letterboxFullBounds.left, letterboxFullBounds.top, letterboxInnerBounds3.left, letterboxFullBounds.bottom), new Rect(letterboxFullBounds.left, letterboxFullBounds.top, letterboxFullBounds.right, letterboxInnerBounds3.top), new Rect(letterboxInnerBounds3.right, letterboxFullBounds.top, letterboxFullBounds.right, letterboxFullBounds.bottom), new Rect(letterboxFullBounds.left, letterboxInnerBounds3.bottom, letterboxFullBounds.right, letterboxFullBounds.bottom)});
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listListOf) {
                if (!((Rect) obj).isEmpty()) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                arrayList4.add(new AppearanceRegion(outerAppearance, (Rect) obj2));
            }
            arrayList2.add(arrayList4);
        }
        letterboxAppearance = new LetterboxAppearance(i2, CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt__IterablesKt.flatten(arrayList2)));
        this.lastLetterboxAppearance = letterboxAppearance;
        return letterboxAppearance;
    }
}
