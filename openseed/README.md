# OpenSeed

Android app to **search and download free, legal torrents**: public-domain books and audiobooks, classic films and TV, Creative-Commons music and live recordings, documentaries, research datasets and open-source software.

Kotlin · Jetpack Compose · Material 3 · MVVM · Room · Coroutines/Flow · libtorrent (via libtorrent4j). Android 9+ (arm64, armv7, x86_64).

## Install

1. Open the repo's **Releases** page and download `OpenSeed.apk` from the newest `openseed-v1.0.N` release
   (or Actions → *OpenSeed* → latest run → artifact `OpenSeed-apk`).
2. On the phone, open the APK. If Android asks, allow "Install unknown apps" for your browser/file manager.
3. Open OpenSeed, allow notifications (used for download progress). Done.

Optional: Settings → Storage location → *Downloads/OpenSeed folder* if you want files to survive an uninstall (asks for "All files access").

## Supported sources

Only sources that distribute their content legally are searched. Pirate indexes are not supported and cannot be added through settings.

| Source | What | Why it's legal | How we access it |
|---|---|---|---|
| Internet Archive | Books (Gutenberg), audiobooks (LibriVox), feature/silent/noir/sci-fi films, cartoons, classic TV, live music (etree), netlabels, Prelinger & NASA films | Curated public-domain / openly-licensed collections only; community-upload collections are excluded | Official Advanced Search + Metadata APIs; every item has an official `_archive.torrent` web-seeded by archive.org |
| LibriVox | Public-domain audiobooks, search by narrator | Recordings are dedicated to the public domain | Official LibriVox API; files/torrents hosted by archive.org |
| Academic Torrents | Datasets, courses, papers | Uploaded by researchers/institutions for research & education | Official RSS feed |
| FOSS Torrents | Open-source software | GPL/MIT/etc. | Official RSS feed |
| DistroWatch | Linux / BSD release images | Official free OS images | Official torrent RSS feed |
| Wikipedia (helper only) | Title identification for incomplete/misspelled titles | – | Public OpenSearch API; nothing is downloaded from it |
| Open Library catalog (no torrents) | Books by any author, incl. commercial ones | Catalog data only | Official search API; shows legal read / borrow / buy / audiobook links |

Commercial titles (e.g. Shwetabh Gangwar's *The Rudest Book Ever*) have no legal torrent, so no torrent is offered. Instead the
search shows the book from the catalog with official links (Open Library borrow, Google Play Books, Kindle, Audible), plus
"find it legally" links (JustWatch for films/series, Spotify for music). "Nothing found" only appears after every
provider has answered, and the provider row above the results shows what each source returned or why it failed.

### Adding a source

Implement `core/source/TorrentSource` against the publisher's official API or feed and register it in `core/source/Sources.all`. Don't scrape sites against their terms.

## Architecture

```
openseed/
├─ core/    pure Kotlin/JVM (unit + live-tested on CI)
│   ├─ source/   TorrentSource implementations (IA, LibriVox, Academic, FOSS, DistroWatch), WikipediaTitles,
│   │            BookCatalog (Open Library), ArchiveWebSeeds (current archive.org servers as web seeds)
│   ├─ search/   QueryParser → SearchEngine (parallel sources, typo-tolerant pass) → Ranker (scoring,
│   │            de-dup by info-hash/canonical key, edition grouping, facets, filters, sort) → recommendations
│   ├─ torrent/  Bencode/.torrent parser, MagnetLink validation, UDP/HTTP TrackerScraper (live seeders/leechers),
│   │            FileSafety (executables, double extensions, RTLO tricks)
│   └─ util/     Http (OkHttp, HTTPS only, cache)
├─ engine/  TorrentEngine on libtorrent4j: .torrent + magnet, file selection, auto-managed queue,
│           pause/resume, speed limits, resume data persisted per torrent (survives restarts)
└─ app/     Android
    ├─ data/      Room (downloads, search history), DataStore settings, SearchRepository
    ├─ download/  DownloadController (engine ↔ DB ↔ UI flows), DownloadService (foreground dataSync
    │             service, Wi-Fi-only, wake lock, notifications)
    └─ ui/        Compose screens: Home · Search · Detail · Downloads · Library · Settings, shared add/review flow
```

Search pipeline: understand query (`by <author>`, `narrator:`, year, language, resolution, category words) → query every enabled source in parallel with timeouts → if fewer than 3 good matches, rerun in fuzzy mode → score by title/creator match + popularity + availability → merge duplicates across sources → group editions/language versions under one card → fetch .torrent metadata and scrape trackers for the top results → apply filters & sort locally (no extra network when you change a filter).

Safety: magnet links are validated; .torrent file lists are checked before download (programs inside a movie/audiobook, `movie.mp4.exe`, right-to-left-override names). Dangerous files start unchecked and need confirmation; for magnets the check runs when the file list arrives and the download is paused if something is suspicious. Executables in Library need a confirmation before opening.

Privacy: no account, no analytics. History and settings stay on the device.

## Building

CI (`.github/workflows/openseed.yml`) runs on every push to `torrent-app`:
- `:core:test` — offline unit tests + live tests against the real source APIs
- `:engine:test` — real BitTorrent downloads (file selection + SHA-1 check, pause/resume/restart persistence, magnet metadata from the swarm)
- `:app:assembleRelease` — signed APK
- Emulator end-to-end test (Android 14): drives the real app with UiAutomator against the live sources — search,
  typo tolerance, audiobooks, filters, commercial-author catalog, software, detail page, review dialog, a real
  download with verified data, pause/resume — and pushes screenshots to the `openseed-e2e` branch
- A GitHub release (`openseed-v1.0.N`) is published only when all of the above pass

Locally: open `openseed/` in Android Studio (JDK 17) and run the `app` configuration, or `./gradlew :app:assembleDebug`.
