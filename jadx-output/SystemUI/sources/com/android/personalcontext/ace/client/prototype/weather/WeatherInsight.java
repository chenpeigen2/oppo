package com.android.personalcontext.ace.client.prototype.weather;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.BundleInsight;
import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WeatherInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    private final List<ChipContent> chipContents;
    private final Set<PublishedContextHint> originHints;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChipContent {
        public static final Companion Companion = new Companion();
        private static final String KEY_ELEMENT_TYPES = "element_types";
        private static final String KEY_END_TIMES = "end_times";
        private static final String KEY_EVENT_TITLES = "event_titles";
        private static final String KEY_LATITUDES = "latitudes";
        private static final String KEY_LOCATION_NAMES = "location_names";
        private static final String KEY_LONGITUDES = "longitudes";
        private static final String KEY_SOURCES = "sources";
        private static final String KEY_SOURCE_L1_DATA_IDS = "source_l1_data_ids";
        private static final String KEY_START_TIMES = "start_times";
        private static final String KEY_SUBTITLES = "sub_titles";
        private static final String KEY_TITLES = "titles";
        public final int elementType;
        private final Instant endTime;
        private final String eventTitle;
        private final Double latitude;
        private final String locationName;
        private final Double longitude;
        private final String source;
        private final String sourceL1DataId;
        private final Instant startTime;
        private final String subtitle;
        private final String title;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final List<ChipContent> fromBundle(Bundle bundle) {
                ArrayList<String> stringArrayList;
                ArrayList<String> stringArrayList2;
                ArrayList<Integer> integerArrayList;
                ArrayList<String> stringArrayList3;
                ArrayList<String> stringArrayList4;
                ArrayList<String> stringArrayList5 = bundle.getStringArrayList(ChipContent.KEY_TITLES);
                if (stringArrayList5 != null && (stringArrayList = bundle.getStringArrayList(ChipContent.KEY_SUBTITLES)) != null && (stringArrayList2 = bundle.getStringArrayList(ChipContent.KEY_LOCATION_NAMES)) != null && (integerArrayList = bundle.getIntegerArrayList(ChipContent.KEY_ELEMENT_TYPES)) != null && (stringArrayList3 = bundle.getStringArrayList(ChipContent.KEY_SOURCES)) != null) {
                    Serializable serializable = bundle.getSerializable(ChipContent.KEY_LATITUDES);
                    ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
                    if (arrayList == null) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    Serializable serializable2 = bundle.getSerializable(ChipContent.KEY_LONGITUDES);
                    ArrayList arrayList2 = serializable2 instanceof ArrayList ? (ArrayList) serializable2 : null;
                    if (arrayList2 != null && (stringArrayList4 = bundle.getStringArrayList(ChipContent.KEY_SOURCE_L1_DATA_IDS)) != null) {
                        Serializable serializable3 = bundle.getSerializable(ChipContent.KEY_START_TIMES);
                        ArrayList arrayList3 = serializable3 instanceof ArrayList ? (ArrayList) serializable3 : null;
                        if (arrayList3 == null) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList3.get(i);
                            i++;
                            Long l = (Long) obj;
                            arrayList4.add(l != null ? Instant.ofEpochMilli(l.longValue()) : null);
                        }
                        Serializable serializable4 = bundle.getSerializable(ChipContent.KEY_END_TIMES);
                        ArrayList arrayList5 = serializable4 instanceof ArrayList ? (ArrayList) serializable4 : null;
                        if (arrayList5 == null) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                        int size2 = arrayList5.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList5.get(i2);
                            i2++;
                            Long l2 = (Long) obj2;
                            arrayList6.add(l2 != null ? Instant.ofEpochMilli(l2.longValue()) : null);
                        }
                        ArrayList<String> stringArrayList6 = bundle.getStringArrayList(ChipContent.KEY_EVENT_TITLES);
                        if (stringArrayList6 == null) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        Integer num = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(stringArrayList5.size()), Integer.valueOf(stringArrayList.size()), Integer.valueOf(stringArrayList2.size()), Integer.valueOf(integerArrayList.size()), Integer.valueOf(stringArrayList3.size()), Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()), Integer.valueOf(stringArrayList4.size()), Integer.valueOf(arrayList4.size()), Integer.valueOf(arrayList6.size()), Integer.valueOf(stringArrayList6.size())}));
                        int iIntValue = num != null ? num.intValue() : 0;
                        ArrayList arrayList7 = new ArrayList(iIntValue);
                        for (int i3 = 0; i3 < iIntValue; i3++) {
                            arrayList7.add(new ChipContent(stringArrayList5.get(i3), stringArrayList.get(i3), stringArrayList2.get(i3), integerArrayList.get(i3).intValue(), stringArrayList3.get(i3), (Double) arrayList.get(i3), (Double) arrayList2.get(i3), stringArrayList4.get(i3), (Instant) arrayList4.get(i3), (Instant) arrayList6.get(i3), stringArrayList6.get(i3)));
                        }
                        return arrayList7;
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            public final void toBundle(Bundle bundle, List<ChipContent> list) {
                List<ChipContent> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ChipContent) it.next()).getTitle());
                }
                bundle.putStringArrayList(ChipContent.KEY_TITLES, new ArrayList<>(arrayList));
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ChipContent) it2.next()).getSubtitle());
                }
                bundle.putStringArrayList(ChipContent.KEY_SUBTITLES, new ArrayList<>(arrayList2));
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((ChipContent) it3.next()).getLocationName());
                }
                bundle.putStringArrayList(ChipContent.KEY_LOCATION_NAMES, new ArrayList<>(arrayList3));
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(Integer.valueOf(((ChipContent) it4.next()).getElementType()));
                }
                bundle.putIntegerArrayList(ChipContent.KEY_ELEMENT_TYPES, new ArrayList<>(arrayList4));
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((ChipContent) it5.next()).getSource());
                }
                bundle.putStringArrayList(ChipContent.KEY_SOURCES, new ArrayList<>(arrayList5));
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it6 = list2.iterator();
                while (it6.hasNext()) {
                    arrayList6.add(((ChipContent) it6.next()).getLatitude());
                }
                bundle.putSerializable(ChipContent.KEY_LATITUDES, new ArrayList(arrayList6));
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it7 = list2.iterator();
                while (it7.hasNext()) {
                    arrayList7.add(((ChipContent) it7.next()).getLongitude());
                }
                bundle.putSerializable(ChipContent.KEY_LONGITUDES, new ArrayList(arrayList7));
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it8 = list2.iterator();
                while (it8.hasNext()) {
                    arrayList8.add(((ChipContent) it8.next()).getSourceL1DataId());
                }
                bundle.putStringArrayList(ChipContent.KEY_SOURCE_L1_DATA_IDS, new ArrayList<>(arrayList8));
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it9 = list2.iterator();
                while (true) {
                    Long lValueOf = null;
                    if (!it9.hasNext()) {
                        break;
                    }
                    Instant startTime = ((ChipContent) it9.next()).getStartTime();
                    if (startTime != null) {
                        lValueOf = Long.valueOf(startTime.toEpochMilli());
                    }
                    arrayList9.add(lValueOf);
                }
                bundle.putSerializable(ChipContent.KEY_START_TIMES, new ArrayList(arrayList9));
                ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it10 = list2.iterator();
                while (it10.hasNext()) {
                    Instant endTime = ((ChipContent) it10.next()).getEndTime();
                    arrayList10.add(endTime != null ? Long.valueOf(endTime.toEpochMilli()) : null);
                }
                bundle.putSerializable(ChipContent.KEY_END_TIMES, new ArrayList(arrayList10));
                ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it11 = list2.iterator();
                while (it11.hasNext()) {
                    arrayList11.add(((ChipContent) it11.next()).getEventTitle());
                }
                bundle.putStringArrayList(ChipContent.KEY_EVENT_TITLES, new ArrayList<>(arrayList11));
            }
        }

        public ChipContent(String str, String str2, String str3, int i, String str4, Double d, Double d2, String str5, Instant instant, Instant instant2, String str6) {
            this.title = str;
            this.subtitle = str2;
            this.locationName = str3;
            this.elementType = i;
            this.source = str4;
            this.latitude = d;
            this.longitude = d2;
            this.sourceL1DataId = str5;
            this.startTime = instant;
            this.endTime = instant2;
            this.eventTitle = str6;
        }

        public final String component1() {
            return this.title;
        }

        public final Instant component10() {
            return this.endTime;
        }

        public final String component11() {
            return this.eventTitle;
        }

        public final String component2() {
            return this.subtitle;
        }

        public final String component3() {
            return this.locationName;
        }

        public final String component5() {
            return this.source;
        }

        public final Double component6() {
            return this.latitude;
        }

        public final Double component7() {
            return this.longitude;
        }

        public final String component8() {
            return this.sourceL1DataId;
        }

        public final Instant component9() {
            return this.startTime;
        }

        public final ChipContent copy(String str, String str2, String str3, int i, String str4, Double d, Double d2, String str5, Instant instant, Instant instant2, String str6) {
            return new ChipContent(str, str2, str3, i, str4, d, d2, str5, instant, instant2, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChipContent)) {
                return false;
            }
            ChipContent chipContent = (ChipContent) obj;
            return Intrinsics.areEqual(this.title, chipContent.title) && Intrinsics.areEqual(this.subtitle, chipContent.subtitle) && Intrinsics.areEqual(this.locationName, chipContent.locationName) && this.elementType == chipContent.elementType && Intrinsics.areEqual(this.source, chipContent.source) && Intrinsics.areEqual(this.latitude, chipContent.latitude) && Intrinsics.areEqual(this.longitude, chipContent.longitude) && Intrinsics.areEqual(this.sourceL1DataId, chipContent.sourceL1DataId) && Intrinsics.areEqual(this.startTime, chipContent.startTime) && Intrinsics.areEqual(this.endTime, chipContent.endTime) && Intrinsics.areEqual(this.eventTitle, chipContent.eventTitle);
        }

        public final int getElementType() {
            return this.elementType;
        }

        public final Instant getEndTime() {
            return this.endTime;
        }

        public final String getEventTitle() {
            return this.eventTitle;
        }

        public final Double getLatitude() {
            return this.latitude;
        }

        public final String getLocationName() {
            return this.locationName;
        }

        public final Double getLongitude() {
            return this.longitude;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getSourceL1DataId() {
            return this.sourceL1DataId;
        }

        public final Instant getStartTime() {
            return this.startTime;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.elementType, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.subtitle), 31, this.locationName), 31);
            String str = this.source;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            Double d = this.latitude;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.longitude;
            int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
            String str2 = this.sourceL1DataId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Instant instant = this.startTime;
            int iHashCode5 = (iHashCode4 + (instant == null ? 0 : instant.hashCode())) * 31;
            Instant instant2 = this.endTime;
            int iHashCode6 = (iHashCode5 + (instant2 == null ? 0 : instant2.hashCode())) * 31;
            String str3 = this.eventTitle;
            return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
        }

        public final ContextInsight toContextInsight() {
            Bundle bundle = new Bundle();
            Companion.toBundle(bundle, CollectionsKt__CollectionsJVMKt.listOf(this));
            return new BundleInsight.Builder().setDataBundle(bundle).build();
        }

        public String toString() {
            String str = this.title;
            String str2 = this.subtitle;
            String str3 = this.locationName;
            String str4 = this.source;
            Double d = this.latitude;
            Double d2 = this.longitude;
            String str5 = this.sourceL1DataId;
            Instant instant = this.startTime;
            Instant instant2 = this.endTime;
            String str6 = this.eventTitle;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ChipContent(title=", str, ", subtitle=", str2, ", locationName=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(this.elementType, str3, ", elementType=", ", source=", sbM);
            sbM.append(str4);
            sbM.append(", latitude=");
            sbM.append(d);
            sbM.append(", longitude=");
            sbM.append(d2);
            sbM.append(", sourceL1DataId=");
            sbM.append(str5);
            sbM.append(", startTime=");
            sbM.append(instant);
            sbM.append(", endTime=");
            sbM.append(instant2);
            sbM.append(", eventTitle=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str6, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            return new WeatherInsight(ChipContent.Companion.fromBundle(bundle), set);
        }
    }

    public WeatherInsight(List<ChipContent> list, Set<PublishedContextHint> set) {
        super(PrototypeInsightId.WeatherInsightId, Companion);
        this.chipContents = list;
        this.originHints = set;
    }

    public final List<ChipContent> component1() {
        return this.chipContents;
    }

    public final Set<PublishedContextHint> component2() {
        return this.originHints;
    }

    public final WeatherInsight copy(List<ChipContent> list, Set<PublishedContextHint> set) {
        return new WeatherInsight(list, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeatherInsight)) {
            return false;
        }
        WeatherInsight weatherInsight = (WeatherInsight) obj;
        return Intrinsics.areEqual(this.chipContents, weatherInsight.chipContents) && Intrinsics.areEqual(this.originHints, weatherInsight.originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        ChipContent.Companion.toBundle(bundle, this.chipContents);
    }

    public final List<ChipContent> getChipContents() {
        return this.chipContents;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final int hashCode() {
        return this.originHints.hashCode() + (this.chipContents.hashCode() * 31);
    }
}
