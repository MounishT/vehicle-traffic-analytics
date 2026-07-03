import { useCallback, useMemo } from 'react';
import { useSearchParams } from 'react-router-dom';

export function usePagination(defaultPage = 0, defaultSize = 10) {
  const [searchParams, setSearchParams] = useSearchParams();

  const page = parseInt(searchParams.get('page') || String(defaultPage), 10);
  const size = parseInt(searchParams.get('size') || String(defaultSize), 10);
  const sortBy = searchParams.get('sortBy') || 'createdAt';
  const sortDir = (searchParams.get('sortDir') || 'desc') as 'asc' | 'desc';
  const search = searchParams.get('search') || undefined;

  const setPage = useCallback(
    (newPage: number) => {
      setSearchParams((prev) => {
        prev.set('page', String(newPage));
        return prev;
      });
    },
    [setSearchParams]
  );

  const setSize = useCallback(
    (newSize: number) => {
      setSearchParams((prev) => {
        prev.set('size', String(newSize));
        prev.set('page', '0');
        return prev;
      });
    },
    [setSearchParams]
  );

  const setSort = useCallback(
    (field: string, dir: 'asc' | 'desc') => {
      setSearchParams((prev) => {
        prev.set('sortBy', field);
        prev.set('sortDir', dir);
        prev.set('page', '0');
        return prev;
      });
    },
    [setSearchParams]
  );

  const setSearch = useCallback(
    (query: string) => {
      setSearchParams((prev) => {
        if (query) {
          prev.set('search', query);
        } else {
          prev.delete('search');
        }
        prev.set('page', '0');
        return prev;
      });
    },
    [setSearchParams]
  );

  const params = useMemo(
    () => ({ page, size, sortBy, sortDir, search }),
    [page, size, sortBy, sortDir, search]
  );

  return { page, size, sortBy, sortDir, search, params, setPage, setSize, setSort, setSearch };
}
