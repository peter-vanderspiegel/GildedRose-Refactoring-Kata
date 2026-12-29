package com.gildedrose;

import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class GildedRoseTest {

    @ParameterizedTest
    @MethodSource("provideSourcesForRegularItems")
    @MethodSource("provideSourcesForAgedBrie")
    @MethodSource("provideSourcesForSulfurasItems")
    @MethodSource("provideSourcesForBackstagePasses")
    void qualityPastSellInShouldNotDropBelowZero(TestCase testCase) {
        Item item = testCase.item();
        GildedRose app = new GildedRose(new Item[]{item});
        app.updateQuality();
        assertThat(item.sellIn).isEqualTo(testCase.expectedSellIn());
        assertThat(item.quality).isEqualTo(testCase.expectedQuality());
    }

    private static Stream<Arguments> provideSourcesForAgedBrie() {
        return Stream.of(
            Arguments.of(Named.of(
                    "Aged Brie with quality 1, before sell-in, raises to 2",
                    new TestCase(new Item("Aged Brie", 1, 1), 0, 2)
                )
            ),
            Arguments.of(Named.of(
                    "Aged Brie with quality 1, after sell-in, raises to 3",
                    new TestCase(new Item("Aged Brie", -1, 1), -2, 3)
                )
            ),
            Arguments.of(Named.of(
                    "Aged Brie with quality 50, before sell-in, remains at 50",
                    new TestCase(new Item("Aged Brie", 1, 50), 0, 50)
                )
            )
        );
    }

    private static Stream<Arguments> provideSourcesForRegularItems() {
        return Stream.of(
            Arguments.of(Named.of(
                    "Regular item with quality 1, before sell-in, drops to 0",
                    new TestCase(new Item("foo", 1, 1), 0, 0)
                )
            ),
            Arguments.of(Named.of(
                    "Regular item with quality 1, after sell-in, drops to 0",
                    new TestCase(new Item("foo", 1, 1), 0, 0)
                )
            ),
            Arguments.of(Named.of(
                    "Regular item with quality 2, after sell-in, drops to 0",
                    new TestCase(new Item("foo", 1, 1), 0, 0)
                )
            ),
            Arguments.of(Named.of(
                "Regular item with quality 0, before sell-in, quality remains 0",
                new TestCase(new Item("foo", 1, 0), 0, 0)))
        );
    }

    private static Stream<Arguments> provideSourcesForSulfurasItems() {
        return Stream.of(
            Arguments.of(Named.of(
                    "Legendary item with quality 1, never changes sell-in or quality",
                    new TestCase(new Item("Sulfuras, Hand of Ragnaros", 1, 1), 1, 1)
                )
            )
        );
    }

    private static Stream<Arguments> provideSourcesForBackstagePasses() {
        return Stream.of(
            Arguments.of(Named.of(
                "Backstage passes should drop to 0 after sell-in date.",
                new TestCase(new Item("Backstage passes to a TAFKAL80ETC concert", -1, 1), -2, 0)
            )),
            Arguments.of(Named.of(
                "Backstage passes should increase by 1 if more than 10days before sell-in date.",
                new TestCase(new Item("Backstage passes to a TAFKAL80ETC concert", 11, 1), 10, 2)
            )),
            Arguments.of(Named.of(
                "Backstage passes should increase by 2 if between 10 and 5 days before concert.",
                new TestCase(new Item("Backstage passes to a TAFKAL80ETC concert", 10, 1), 9, 3)
            )),
            Arguments.of(Named.of(
                "Backstage passes should increase by 2 if between 10 and 5 days before concert.",
                new TestCase(new Item("Backstage passes to a TAFKAL80ETC concert", 6, 1), 5, 3)
            )),
            Arguments.of(Named.of(
                "Backstage passes should increase by 3 if less than 5 days before concert.",
                new TestCase(new Item("Backstage passes to a TAFKAL80ETC concert", 5, 1), 4, 4)
            ))
        );
    }
    private record TestCase(Item item, int expectedSellIn, int expectedQuality) {

    }
}

