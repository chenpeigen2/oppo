package androidx.car.app.model;

import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.messaging.model.ConversationItem;
import androidx.car.app.model.ActionStrip;
import androidx.car.app.model.Header;
import androidx.car.app.model.ItemList;
import androidx.car.app.model.constraints.ActionsConstraints;
import androidx.car.app.model.constraints.CarTextConstraints;
import androidx.car.app.utils.CollectionUtils;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public final class ListTemplate implements Template {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;

    @Deprecated
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Header mHeader;

    @Deprecated
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;

    @Deprecated
    private final CarText mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public ActionStrip mActionStrip;
        public List mActions;
        public Header mHeader;
        public Action mHeaderAction;
        public boolean mIsLoading;
        public List mSectionedLists;
        public ItemList mSingleList;
        public CarText mTitle;

        @Deprecated
        public Builder setActionStrip(ActionStrip actionStrip) {
            ActionsConstraints actionsConstraints = ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE;
            Objects.requireNonNull(actionStrip);
            actionsConstraints.validateOrThrow(actionStrip.getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public Builder setHeader(Header header) {
            if (header.getStartHeaderAction() != null) {
                this.mHeaderAction = header.getStartHeaderAction();
            }
            if (header.getTitle() != null) {
                this.mTitle = header.getTitle();
            }
            if (!header.getEndHeaderActions().isEmpty()) {
                ActionStrip.Builder builder = new ActionStrip.Builder();
                builder.mActions = new ArrayList();
                builder.mAddedActionTypes = new HashSet();
                VarHandle.storeStoreFence();
                for (Action action : header.getEndHeaderActions()) {
                    Objects.requireNonNull(action);
                    int type = action.getType();
                    if (type != 1 && builder.mAddedActionTypes.contains(Integer.valueOf(type))) {
                        Gson$$ExternalSyntheticBUOutline0.m(action, "Duplicated action types are disallowed: ");
                        return null;
                    }
                    CarText title = action.getTitle();
                    if (title != null) {
                        CarTextConstraints.CONSERVATIVE.validateOrThrow(title);
                    }
                    builder.mAddedActionTypes.add(Integer.valueOf(type));
                    builder.mActions.add(action);
                }
                if (builder.mActions.isEmpty()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Action strip must contain at least one action");
                    return null;
                }
                this.mActionStrip = new ActionStrip(builder);
            }
            this.mHeader = header;
            return this;
        }

        @Deprecated
        public Builder setHeaderAction(Action action) {
            ActionsConstraints actionsConstraints = ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER;
            Objects.requireNonNull(action);
            actionsConstraints.validateOrThrow(Collections.singletonList(action));
            this.mHeaderAction = action;
            return this;
        }

        public Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public Builder setSingleList(ItemList itemList) {
            Objects.requireNonNull(itemList);
            this.mSingleList = itemList;
            this.mSectionedLists.clear();
            return this;
        }

        @Deprecated
        public Builder setTitle(CharSequence charSequence) {
            Objects.requireNonNull(charSequence);
            CarText carTextCreate = CarText.create(charSequence);
            this.mTitle = carTextCreate;
            CarTextConstraints.TEXT_ONLY.validateOrThrow(carTextCreate);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TruncateCounter {
        public int mRemainingItems;
    }

    public ListTemplate(Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mTitle = builder.mTitle;
        this.mHeaderAction = builder.mHeaderAction;
        this.mSingleList = builder.mSingleList;
        this.mSectionedLists = CollectionUtils.unmodifiableCopy(builder.mSectionedLists);
        this.mActionStrip = builder.mActionStrip;
        this.mActions = CollectionUtils.unmodifiableCopy(builder.mActions);
        this.mHeader = builder.mHeader;
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        TruncateCounter truncateCounter = new TruncateCounter();
        truncateCounter.mRemainingItems = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), truncateCounter), sectionedItemList.getHeader().toCharSequence()));
            if (truncateCounter.mRemainingItems <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, TruncateCounter truncateCounter) {
        ItemList.Builder builder = new ItemList.Builder(itemList);
        builder.mItems.clear();
        for (Item item : itemList.getItems()) {
            if (!(item instanceof ConversationItem)) {
                if (truncateCounter.mRemainingItems < 1) {
                    break;
                }
                List list = builder.mItems;
                Objects.requireNonNull(item);
                list.add(item);
                truncateCounter.mRemainingItems--;
            } else {
                ConversationItem conversationItem = (ConversationItem) item;
                if (truncateCounter.mRemainingItems < 2) {
                    break;
                }
                ConversationItem.Builder builder2 = new ConversationItem.Builder();
                builder2.mIndexable = true;
                builder2.mId = conversationItem.getId();
                builder2.mTitle = conversationItem.getTitle();
                builder2.mSelf = conversationItem.getSelf();
                builder2.mIcon = conversationItem.getIcon();
                builder2.mIsGroupConversation = conversationItem.isGroupConversation();
                builder2.mConversationCallbackDelegate = conversationItem.getConversationCallbackDelegate();
                builder2.mMessages = conversationItem.getMessages();
                builder2.mActions = new ArrayList(conversationItem.getActions());
                VarHandle.storeStoreFence();
                int i = truncateCounter.mRemainingItems - 1;
                truncateCounter.mRemainingItems = i;
                int iMin = Math.min(i, 10);
                int size = conversationItem.getMessages().size();
                int iMin2 = Math.min(size, iMin);
                builder2.setMessages(conversationItem.getMessages().subList(size - iMin2, size));
                builder.mItems.add(new ConversationItem(builder2));
                truncateCounter.mRemainingItems -= iMin2;
            }
        }
        if (builder.mOnSelectedDelegate != null) {
            int size2 = ((ArrayList) builder.mItems).size();
            if (size2 == 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("A selectable list cannot be empty");
                return null;
            }
            if (builder.mSelectedIndex >= size2) {
                Path$$ExternalSyntheticBUOutline0.m$1(TimerSpan$$ExternalSyntheticOutline0.m(builder.mSelectedIndex, size2, ") is larger than the size of the list (", ")", new StringBuilder("The selected item index (")));
                return null;
            }
            for (Item item2 : builder.mItems) {
                if (ItemList.getOnClickDelegate(item2) != null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    return null;
                }
                if (ItemList.getToggle(item2) != null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Items that belong to selectable lists can't have a toggle");
                    return null;
                }
            }
        }
        return new ItemList(builder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListTemplate)) {
            return false;
        }
        ListTemplate listTemplate = (ListTemplate) obj;
        return this.mIsLoading == listTemplate.mIsLoading && Objects.equals(this.mTitle, listTemplate.mTitle) && Objects.equals(this.mHeaderAction, listTemplate.mHeaderAction) && Objects.equals(this.mSingleList, listTemplate.mSingleList) && Objects.equals(this.mSectionedLists, listTemplate.mSectionedLists) && Objects.equals(this.mActionStrip, listTemplate.mActionStrip) && Objects.equals(this.mActions, listTemplate.mActions) && Objects.equals(this.mHeader, listTemplate.mHeader);
    }

    @Deprecated
    public ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public Header getHeader() {
        Header header = this.mHeader;
        if (header != null) {
            return header;
        }
        if (this.mTitle == null && this.mHeaderAction == null && this.mActionStrip == null) {
            return null;
        }
        Header.Builder builder = new Header.Builder();
        CarText carText = this.mTitle;
        if (carText != null) {
            builder.setTitle(carText);
        }
        Action action = this.mHeaderAction;
        if (action != null) {
            builder.setStartHeaderAction(action);
        }
        ActionStrip actionStrip = this.mActionStrip;
        if (actionStrip != null) {
            for (Action action2 : actionStrip.getActions()) {
                List list = builder.mEndHeaderActions;
                Objects.requireNonNull(action2);
                list.add(action2);
            }
        }
        return builder.build();
    }

    @Deprecated
    public Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public List<SectionedItemList> getSectionedLists() {
        List<SectionedItemList> list = this.mSectionedLists;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public ItemList getSingleList() {
        return this.mSingleList;
    }

    @Deprecated
    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mIsLoading), this.mTitle, this.mHeaderAction, this.mSingleList, this.mSectionedLists, this.mActionStrip, this.mHeader);
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.mIsLoading = isLoading();
        builder.mHeaderAction = getHeaderAction();
        builder.mTitle = getTitle();
        builder.mSingleList = getSingleList();
        builder.mSectionedLists = new ArrayList(getSectionedLists());
        builder.mActionStrip = getActionStrip();
        builder.mActions = new ArrayList(getActions());
        builder.mHeader = getHeader();
        VarHandle.storeStoreFence();
        return builder;
    }

    public String toString() {
        return "ListTemplate";
    }

    private ListTemplate() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mHeaderAction = null;
        this.mSingleList = null;
        List list = Collections.EMPTY_LIST;
        this.mSectionedLists = list;
        this.mActionStrip = null;
        this.mActions = list;
        this.mHeader = null;
    }
}
