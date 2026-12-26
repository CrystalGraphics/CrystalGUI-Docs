package com.example.gatefold;

import static com.example.gatefold.Album.line;
import static com.example.gatefold.Album.song;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** The library, newest first. The artists, albums and words are made up. */
public final class Records {

    private static final String WHITE = "#ffffff";
    private static final String BLACK = "#14181c";

    public static final List<Album> ALL = Collections.unmodifiableList(Arrays.asList(
            Album.of("third_time", "Third Time, Same Door", "Inès Moreau", 2024, "#2143c2", "#ffd5de", "Knock 3:04", "Same Door 3:41",
                    "Blue Coat, Pink Lining 4:12", "Every Second Tuesday 2:58", "You Again 3:33", "Threshold 5:20"),
            Album.of("two_for_tuesday", "Two for Tuesday", "Lenny Okafor Quintet", 1963, "#e2542b", "#1c0d08", "Two for Tuesday 6:11",
                    "Pith 4:48", "Blues for the Late Bus 7:36", "Lenny Leaves Early 5:02", "Peel Me One 3:57"),
            Album.of("undertow", "Undertow", "KELP", 2023, "#004beb", WHITE, "Shelf Break 5:41", "Undertow 4:12", "Cold Seep 6:55",
                    "Forty Fathoms 3:38", "Lanternfish 4:47", "Slack Tide 7:20", "Holdfast 5:06", "What the Nets Brought Up 9:13"),
            Album.of("small_room", "Nocturnes for a Small Room", "Ilse Varga", 2018, "#efe6d2", "#2a211a", "No. 1, Window Open 3:22",
                    "No. 2, Kettle 2:15", "No. 3, for the Neighbour 4:40", "No. 4, Rain on the Skylight 5:31", "No. 5, Wrong Key 1:58",
                    "No. 6, Lamp 6:04"),
            Album.of("long_way", "The Long Way", "Dust & Daughter", 2016, "#9a5a22", "#fff3cf", "Petaluma 3:49", "Dad Drives 4:20",
                    "The Long Way 5:13", "Gas Station Peaches 2:51", "Map Upside Down 3:37", "Are We There 4:59"),
            Album.of("good_posture", "Good Posture", "Agnes Fell", 2022, "#0f7f97", WHITE, "Chin Up 2:12", "Pearls 2:40", "Good Posture 3:05",
                    "Don't Touch the Lace 1:49", "Four Hundred Years of This 4:26"),
            Album.of("rent_day", "Rent Day", "Marcus Tenn", 2025, "#121212", "#f4f4f2", "First of the Month 3:18", "Landlord Knocks 2:44",
                    "Hood Up 3:52", "Uncle Said 4:07", "Receipts (feat. Dell Amara) 3:29", "Rent Day 5:46", "Paid 1:33"),
            Album.of("dont_wait_up", "Don't Wait Up", "Teo Baptiste", 2021, "#417a6e", "#ffe04a", "Keys 2:59", "Don't Wait Up 3:26",
                    "Brick Lane at Two 4:14", "Passenger Side 3:08", "Left the Heater On 3:45"),
            Album.of("far_side", "The Far Side of the Week", "Haul Road", 2020, "#171717", "#f1f1f1", "Monday, Early 4:18", "Gravel 3:02",
                    "Night Shift at the Quarry 8:47", "Lamplight 2:35", "The Far Side of the Week 11:20", "Tare Weight 5:09",
                    "Home by Another Road 6:31"),
            Album.of("yellow_room", "The Yellow Room", "Wilhelmina Ashe", 2019, "#e5c04f", "#14202a", song("Company's Here 3:12"),
                    song("Second-Best China 2:47"), song("Somebody's Cousin from Tulsa 4:05"),
                    song("Sit Up Straight 3:31", line(0, "elbows in, chin up\nhands where I can see"),
                            line(38, "don’t tell the company\nwhat you told me"), line(70, "sit up straight\nthe paint’s still wet"),
                            line(87, "you’ve not been looked at\nlong enough yet"), line(126, "mind the good vase\nmind your dress"),
                            line(164, "yellow’s not a colour\nit’s a guest")),
                    song("He Only Came for the Piano 5:18"), song("Vase (Interlude) 1:22"), song("Everyone's Gone Home but You 3:49"),
                    song("If You Don't Like the Wallpaper, You're Welcome to Leave 6:02"), song("The Good Chair 4:26"),
                    song("Nobody Sits There 2:08"), song("Lamp Out 4:21")).wide(2560, 1600, -0.2303f, 0.0225f, 1.2404f),
            Album.of("low_ground", "Low Ground", "Sel Anders", 2017, "#c9b8a8", "#1f1b1a", "Low Ground 9:40", "Two Figures 7:15",
                    "Lee Side 11:02", "Salt 6:28"),
            Album.of("loud_enough", "Loud Enough", "Heavy Lorry", 1981, "#0d0d0e", "#d2d2d6", "Loud Enough 4:02", "Brake Lights 3:35",
                    "Ask Your Mother 3:51", "Double Yellow 4:44", "Diesel 3:12", "Nobody's Sleeping 5:27"),
            Album.of("second_encore", "Second Encore", "Celeste Marchetti", 1998, "#8d0d0a", WHITE, "Applause 0:48",
                    "One More, Then Bed (Live) 5:16", "Addio, Taxi (Live) 4:33", "The One You Came For (Live) 6:49", "Band Introductions 3:20",
                    "Second Encore (Live) 7:58"),
            Album.of("sang_til_vannet", "Sang til vannet", "Solveig Aasen Trio", 2015, "#121a22", "#f6efe4", song("Isbrudd 4:10"),
                    song("Porch Light 4:57", line(0, "I left the porch light\non for you"),
                            line(2.8, "and the swan\ntook it for the moon"), line(6.5, "now every night\nit’s waiting there"),
                            line(10, "the whole lake\nholding still"), line(48, "I walked down to the water\nwith nothing to say"),
                            line(52, "the reeds had all the answers\nand looked the other way"), line(205, "so I leave it on\nfor both of you")),
                    song("Vinterhav 6:22"), song("Sang til vannet 5:35"), song("Two Coats 3:48")).wide(2560, 1707, -0.4719f, -0.0702f, 1.7618f),
            Album.of("long_weekend", "Long Weekend", "Palm Radio", 2022, "#f0459f", "#fff4d6", "Out of Office 2:46", "Inflatable 3:09",
                    "Long Weekend 3:22", "Sunscreen 2:58", "It's Only Friday 3:40", "Tuesday (Reprise) 1:15"),
            Album.of("sorry_i_missed_you", "Sorry I Missed You", "Odile Farrow", 2021, "#eeeded", "#c8281e", "After the Tone 1:04",
                    "Sorry I Missed You 3:47", "Curly Cord 2:55", "Hold Music 4:30", "You Have No New Messages 5:12"),
            Album.of("truckstop", "Truckstop Gold, Disc 2", "Various", 1994, "#d9571c", "#fff36b", "Eighteen Wheels (and Counting) 3:01",
                    "My Baby Left at Junction Nine 2:49", "All-Day Breakfast 2:33", "Convoy of One 3:27", "Tarpaulin Heart 4:04",
                    "Last Coffee Before Doncaster 3:16"),
            Album.of("gentlemen", "Gentlemen, Please", "The Understudies", 2023, "#18699a", WHITE, "House Lights 5:41",
                    "Gentlemen, Please 4:12", "Whose Hat Is This? 3:55", "Third From the Left 3:38", "I Know All His Lines 4:47", "Matinée 2:20",
                    "Broken Leg 5:06", "He's Never Been Ill a Day in His Life 7:13"),
            Album.of("soft_landing", "Soft Landing", "Mina Oyelaran", 2020, "#1c5a58", "#ffe3dc", "Cabin Lights 3:36", "Soft Landing 4:08",
                    "Seat by the Wing 3:51", "Cloud, Then Cloud 6:17", "Arrivals 2:39"),
            Album.of("concrete_mercy", "Concrete Mercy", "Pale Ordinance", 2014, "#262626", "#f2f2f2", "Ring Road 4:55",
                    "Concrete Mercy 6:40", "Underpass Psalm 8:12", "Condemned 3:58", "Stairwell C 10:06"),
            Album.of("every_summer", "Every Summer Since", "Hollis & Wren", 2018, "#f4c9bd", "#24433d", "Every Summer Since 3:44",
                    "Towels 2:36", "Hollis Can't Swim 3:18", "Last Ferry 4:51", "September, Then 4:02"),
            Album.of("two_oscillators", "Studies for Two Oscillators", "Oskar Lindqvist", 1971, "#1d5a50", "#f0d58a", "Study 1 2:20",
                    "Study 2, Slower 5:44", "Study 4 3:03", "Study 7, with Radiator 8:19", "Study 9 1:41"),
            Album.of("one_red_light", "One Red Light & Nobody Home", "Marlow Pike", 2012, "#0e1730", "#f4efe9", "One Red Light 4:13",
                    "Chimney 3:28", "Night Bus to Nowhere Much 5:36", "Nobody Home 4:44"),
            Album.of("suspension", "Suspension", "Aerialist", 2019, "#f3f3f5", "#a9301f", "Cable 5:02", "Suspension 6:33", "Fog Signal 4:29",
                    "Toll 3:17", "Span 7:48"),
            Album.of("wire_drawing", "Wire Drawing", "MTRK", 2024, "#0b3d1b", "#d9ff3f", "Draw 7:02", "Filament 6:24", "Short Circuit 5:58",
                    "Earth, Live, Neutral 8:31"),
            Album.of("snow_line", "Snow Line", "Edith Rawnsley", 1959, "#d9cbb0", "#5b2b32", "The Porter's Song 2:44", "Snow Line 3:10",
                    "Tea at Darjeeling 1:57", "Seven Goats 2:21", "Song for a Broken Boot 3:35"),
            Album.of("upstairs", "Upstairs Neighbours", "Flat 9", 2023, "#d97a06", "#fff1d6", "Footsteps 2:52", "Upstairs Neighbours 3:14",
                    "What Do They Do Up There 3:46", "Broom Handle 2:18", "They're Moving Out 4:39"),
            Album.of("da_capo", "Da Capo", "Brandt Quartet", 2009, "#e9e4d6", "#b5270f", "I. Spiral 6:18", "II. Down Again 4:57",
                    "III. Landing 3:26", "IV. Da Capo 8:05"),
            Album.of("tides_2", "Tides, Vol. 2", "Tides", 2017, "#2c5b74", WHITE, "i 12:10", "ii 14:32", "iii 9:47")));

    private Records() {
    }

    /** A player that carries on from where somebody stopped listening. */
    static Player lastNight() {
        Player player = new Player();
        player.play(get("yellow_room").songs.get(3));
        player.seek(71);
        player.queue(Arrays.asList(get("gentlemen").songs.get(2), get("undertow").songs.get(2), get("long_weekend").songs.get(2),
                get("sang_til_vannet").songs.get(1), get("rent_day").songs.get(5), get("third_time").songs.get(1),
                get("two_for_tuesday").songs.get(2), get("loud_enough").songs.get(1), get("good_posture").songs.get(3),
                get("truckstop").songs.get(3), get("low_ground").songs.get(1), get("upstairs").songs.get(2)));
        return player;
    }

    public static Album get(String id) {
        for (Album album : ALL) {
            if (album.id.equals(id)) {
                return album;
            }
        }
        throw new IllegalArgumentException("no album " + id);
    }
}
